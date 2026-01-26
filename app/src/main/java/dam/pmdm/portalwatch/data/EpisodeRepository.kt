package dam.pmdm.portalwatch.data

import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.portalwatch.model.Episode

class EpisodeRepository {

    private val db = FirebaseFirestore.getInstance()

    fun saveWatchedEpisodes(
        userId: String,
        episodes: List<Episode>,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        val batch = db.batch()

        val userEpisodesRef = db
            .collection("users")
            .document(userId)
            .collection("watchedEpisodes")

        episodes.forEach { episode ->
            val docRef = userEpisodesRef.document(episode.id.toString())

            val data = hashMapOf(
                "name" to episode.name,
                "episode" to episode.episode,
                "air_date" to episode.air_date,
                "characters" to episode.characters,
                "viewed" to true
            )

            batch.set(docRef, data)
        }

        batch.commit()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it) }
    }
}
