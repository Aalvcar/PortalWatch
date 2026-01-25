package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import dam.pmdm.portalwatch.ui.EpisodeDetailViewModel

class DetailsEpisodeFragment : Fragment() {

    private val viewModel: EpisodeDetailViewModel by viewModels()
    private lateinit var characterAdapter: CharacterAdapter

    private val episodeId: Int by lazy {
        requireArguments().getInt("episodeId")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_details_episode, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar el adapter de personajes con lista vacía
        characterAdapter = CharacterAdapter(emptyList())

        // RecyclerView de personajes (grid 3 columnas)
        val rvCharacters = view.findViewById<RecyclerView>(R.id.rvCharactersGrid)
        rvCharacters.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = characterAdapter
        }

        // Observamos el episodio
        viewModel.episode.observe(viewLifecycleOwner) { episode ->
            episode?.let {
                view.findViewById<TextView>(R.id.tvEpisodeName)?.text = it.name
                view.findViewById<TextView>(R.id.tvEpisodeCode)?.text = it.episode
                view.findViewById<TextView>(R.id.tvEpisodeAirDate)?.text = it.air_date

                // Cargar los personajes del episodio
                viewModel.loadCharacters(it.characters)
            }
        }

        // Observamos la lista de personajes
        viewModel.characters.observe(viewLifecycleOwner) { characters ->
            characterAdapter.updateList(characters)
        }

        // Observamos errores
        viewModel.error.observe(viewLifecycleOwner) { errorMsg ->
            errorMsg?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
            }
        }

        // Cargar datos del episodio
        viewModel.loadEpisode(episodeId)
    }
}
