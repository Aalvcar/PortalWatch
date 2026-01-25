package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import dam.pmdm.portalwatch.databinding.FragmentHomeBinding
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

        // Configurar spinner
        val adapterSpinner = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.filter_options)
        )
        binding.spinnerFilter.adapter = adapterSpinner
        binding.spinnerFilter.setSelection(0) // Todos por defecto

        // Inicializar adapter
        episodeAdapter = EpisodeAdapter(
            emptyList(),
            onEpisodeClick = { episode ->
                val bundle = bundleOf("episodeId" to episode.id)
                findNavController().navigate(
                    R.id.detailsEpisodeFragment,
                    bundle
                )
            },
            onSelectionChanged = { hasSelection ->
                binding.btnSeen.visibility =
                    if (hasSelection) View.VISIBLE else View.GONE
            }
        )

        binding.btnSeen.setOnClickListener {
            episodeAdapter.clearSelection()
        }
        // Configurar RecyclerView
        binding.rvEpisodes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = episodeAdapter
        }

        // Observar datos
        episodesViewModel.episodes.observe(viewLifecycleOwner) { list ->
            episodeAdapter.updateList(list)
            println("Episodios recibidos: ${list.size}")

        }

        // Cargar episodios
        episodesViewModel.loadEpisodes()


    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
