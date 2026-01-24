package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import dam.pmdm.portalwatch.ui.EpisodeDetailViewModel

class DetailsEpisodeFragment : Fragment() {

    private val viewModel: EpisodeDetailViewModel by viewModels()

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

        // Llamada al API
        viewModel.loadEpisode(episodeId)

        // Observamos el episodio
        viewModel.episode.observe(viewLifecycleOwner) { episode ->
            episode?.let {
                view.findViewById<TextView>(R.id.tvEpisodeName)?.text = it.name
                view.findViewById<TextView>(R.id.tvEpisodeCode)?.text = it.episode
                view.findViewById<TextView>(R.id.tvEpisodeAirDate)?.text = it.air_date
            }
        }

        // Observamos errores
        viewModel.error.observe(viewLifecycleOwner) { errorMsg ->
            errorMsg?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
