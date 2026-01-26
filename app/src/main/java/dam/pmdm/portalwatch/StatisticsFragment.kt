package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.firebase.auth.FirebaseAuth
import dam.pmdm.portalwatch.ui.EpisodeViewModel

class StatisticsFragment : Fragment() {

    private val episodesViewModel: EpisodeViewModel by viewModels()

    private lateinit var tvSeenCount: TextView
    private lateinit var tvPercentage: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_statistics, container, false)
        tvSeenCount = view.findViewById(R.id.tvSeenCount)
        tvPercentage = view.findViewById(R.id.tvPercentage)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        // Cargar episodios y sincronizar vistos
        episodesViewModel.loadEpisodes(uid)

        episodesViewModel.episodes.observe(viewLifecycleOwner) { episodes ->
            val total = episodes.size
            val seen = episodes.count { it.watched }
            val percentage = if (total > 0) (seen * 100) / total else 0

            tvSeenCount.text = getString(R.string.seen_count, seen, total)
            tvPercentage.text = getString(R.string.percentage_completed, percentage)
        }
    }
}
