package dam.pmdm.portalwatch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.portalwatch.model.Episode

class EpisodeAdapter(
    private var episodes: List<Episode>,
    private val onEpisodeClick: (Episode) -> Unit,
    private val onSelectionChanged: (Boolean) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    private val selectedEpisodes = mutableSetOf<Int>()

    inner class EpisodeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvEpisodeName)
        val code: TextView = itemView.findViewById(R.id.tvEpisodeCode)
        val date: TextView = itemView.findViewById(R.id.tvAirDate)
        val checkbox: CheckBox = itemView.findViewById(R.id.cbEpisode)

        fun bind(episode: Episode) {

            name.text = episode.name
            code.text = episode.episode
            date.text = episode.air_date

            itemView.setOnClickListener {
                if (selectedEpisodes.isNotEmpty()) {
                    toggleSelection(episode)
                } else {
                    onEpisodeClick(episode)
                }
            }

            itemView.setOnLongClickListener {
                toggleSelection(episode)
                true
            }

            checkbox.visibility =
                if (selectedEpisodes.isNotEmpty()) View.VISIBLE else View.GONE

            checkbox.isChecked = selectedEpisodes.contains(episode.id)

            checkbox.setOnClickListener {
                toggleSelection(episode)
            }
        }

        private fun toggleSelection(episode: Episode) {
            if (selectedEpisodes.contains(episode.id)) {
                selectedEpisodes.remove(episode.id)
            } else {
                selectedEpisodes.add(episode.id)
            }

            onSelectionChanged(selectedEpisodes.isNotEmpty())
            notifyDataSetChanged()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode_card, parent, false)
        return EpisodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        holder.bind(episodes[position])
    }

    override fun getItemCount(): Int = episodes.size

    fun updateList(newList: List<Episode>) {
        episodes = newList
        notifyDataSetChanged()
    }

    fun getSelectedEpisodes(): List<Episode> {
        return episodes.filter { selectedEpisodes.contains(it.id) }
    }

    fun clearSelection() {
        selectedEpisodes.clear()
        onSelectionChanged(false)
        notifyDataSetChanged()
    }
}
