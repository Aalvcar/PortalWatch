package dam.pmdm.portalwatch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.portalwatch.model.Episode

class EpisodeAdapter(
    private var episodes: List<Episode>,
    private val onEpisodeClick: (Episode) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    inner class EpisodeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvEpisodeName)
        val code: TextView = itemView.findViewById(R.id.tvEpisodeCode)
        val date: TextView = itemView.findViewById(R.id.tvAirDate)

        fun bind(episode: Episode) {
            itemView.setOnClickListener {
                onEpisodeClick(episode)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode_card, parent, false)
        return EpisodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val episode = episodes[position]
        holder.name.text = episode.name
        holder.code.text = episode.episode
        holder.date.text = episode.air_date
        holder.bind(episodes[position])

    }

    override fun getItemCount(): Int = episodes.size

    fun updateList(newList: List<Episode>) {
        episodes = newList
        notifyDataSetChanged()
    }
}
