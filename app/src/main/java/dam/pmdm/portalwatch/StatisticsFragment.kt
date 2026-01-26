package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.echo.holographlibrary.PieGraph
import com.echo.holographlibrary.PieSlice
import com.google.firebase.auth.FirebaseAuth
import dam.pmdm.portalwatch.ui.EpisodeViewModel

class StatisticsFragment : Fragment() {

    private val episodesViewModel: EpisodeViewModel by activityViewModels()

    private lateinit var tvSeenCount: TextView
    private lateinit var tvPercentage: TextView
    private lateinit var legend: TextView
    private lateinit var pieGraph: PieGraph

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_statistics, container, false)

        tvSeenCount = view.findViewById(R.id.tvSeenCount)
        tvPercentage = view.findViewById(R.id.tvPercentage)
        legend = view.findViewById(R.id.leyend)
        pieGraph = view.findViewById(R.id.pieGraph)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        // Asegura que haya datos aunque vengas directo a esta pantalla
        if (episodesViewModel.episodes.value.isNullOrEmpty()) {
            episodesViewModel.loadEpisodes(uid)
        }

        episodesViewModel.episodes.observe(viewLifecycleOwner) { episodes ->

            if (episodes.isEmpty()) return@observe

            val total = episodes.size
            val seen = episodes.count { it.watched }
            val unseen = total - seen
            val percentage = (seen * 100) / total

            tvSeenCount.text = getString(R.string.seen_count, seen, total)
            tvPercentage.text = getString(R.string.percentage_completed, percentage)
            legend.text = getString(R.string.legend_stats, seen, unseen)

            pieGraph.removeSlices()


            val colorSeen = requireContext().getColor(R.color.colorSecondary)
            val colorUnseen = requireContext().getColor(R.color.colorPrimaryVariant)

            val sliceSeen = PieSlice().apply {
                color = colorSeen
                value = seen.toFloat()
                title = getString(R.string.seen)
            }

            val sliceUnseen = PieSlice().apply {
                color = colorUnseen
                value = unseen.toFloat()
                title = getString(R.string.unseen)
            }

            if (seen > 0) pieGraph.addSlice(sliceSeen)
            if (unseen > 0) pieGraph.addSlice(sliceUnseen)
        }
    }
}
