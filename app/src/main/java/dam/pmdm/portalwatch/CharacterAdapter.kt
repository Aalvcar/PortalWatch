package dam.pmdm.portalwatch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.portalwatch.model.Characters
import coil.load


class CharacterAdapter(
    private var characters: List<Characters>
) : RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>() {

    inner class CharacterViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.ivCharacterImage)
        val name: TextView = itemView.findViewById(R.id.tvCharacterName)
        val location: TextView = itemView.findViewById(R.id.tvCharacterLocation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CharacterViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_character_card, parent, false)
        return CharacterViewHolder(view)
    }

    override fun onBindViewHolder(holder: CharacterViewHolder, position: Int) {
        val character = characters[position]
        holder.name.text = character.name
        holder.location.text = character.location.name
        holder.image.load(character.image) {
            placeholder(R.drawable.loader)
            error(R.drawable.loader)
            crossfade(2000)
        }
    }

    override fun getItemCount(): Int = characters.size

    fun updateList(newList: List<Characters>) {
        characters = newList
        notifyDataSetChanged()
    }
}
