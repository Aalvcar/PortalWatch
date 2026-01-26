package dam.pmdm.portalwatch

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.portalwatch.data.EpisodeRepository
import dam.pmdm.portalwatch.databinding.FragmentHomeBinding
import dam.pmdm.portalwatch.model.Episode
import dam.pmdm.portalwatch.ui.EpisodeViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var episodeAdapter: EpisodeAdapter
    private val episodesViewModel: EpisodeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        // Spinner
        val adapterSpinner = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.filter_options)
        )
        binding.spinnerFilter.adapter = adapterSpinner
        binding.spinnerFilter.setSelection(0)
        binding.spinnerFilter.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedOption = parent?.getItemAtPosition(position).toString()
                    filterEpisodes(selectedOption)
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            }

        // Adapter
        episodeAdapter = EpisodeAdapter(
            emptyList(),
            onEpisodeClick = { episode ->
                val bundle = bundleOf("episodeId" to episode.id)
                findNavController().navigate(R.id.detailsEpisodeFragment, bundle)
            },
            onSelectionChanged = { hasSelection ->
                binding.btnSeen.visibility = if (hasSelection) View.VISIBLE else View.GONE
            }
        )

        binding.rvEpisodes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = episodeAdapter
        }

        val repository = EpisodeRepository()

        // Observers
        episodesViewModel.episodes.observe(viewLifecycleOwner) { list ->
            episodeAdapter.updateList(list)
        }

        // Cargar episodios y sincronizar vistos
        episodesViewModel.loadEpisodes(uid)
        filterEpisodes(binding.spinnerFilter.selectedItem.toString())

        // Botón visto
        binding.btnSeen.setOnClickListener {
            val selectedEpisodes = episodeAdapter.getSelectedEpisodes()
            if (selectedEpisodes.isEmpty()) return@setOnClickListener

            repository.saveWatchedEpisodes(
                userId = uid,
                episodes = selectedEpisodes,
                onSuccess = {
                    selectedEpisodes.forEach { it.watched = true }
                    episodeAdapter.clearSelection()
                    binding.btnSeen.visibility = View.GONE
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.episodes_saved_success),
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onError = {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.episodes_saved_error),
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }

    private fun filterEpisodes(option: String) {
        val allEpisodes = episodesViewModel.episodes.value ?: emptyList()
        val filteredList = when {
            option.contains("vistos", ignoreCase = true) -> allEpisodes.filter { it.watched }
            else -> allEpisodes
        }
        episodeAdapter.updateList(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
