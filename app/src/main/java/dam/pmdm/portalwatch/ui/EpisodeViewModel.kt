package dam.pmdm.portalwatch.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.portalwatch.api.RetrofitInstance
import dam.pmdm.portalwatch.model.Episode
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class EpisodeViewModel : ViewModel() {

    private val _episodes = MutableLiveData<List<Episode>>()
    val episodes: LiveData<List<Episode>> = _episodes

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    /**
     * Carga todos los episodios desde la API y sincroniza los vistos de Firestore
     */
    fun loadEpisodes(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                // 1. Traer todos los episodios de la API
                val allEpisodes = mutableListOf<Episode>()
                var page = 1
                var hasNext = true

                while (hasNext) {
                    val response = if (page == 1) {
                        RetrofitInstance.api.getAllEpisodes()
                    } else {
                        RetrofitInstance.api.getNextAllEpisodes(page)
                    }

                    allEpisodes.addAll(response.results)
                    hasNext = response.info.next != null
                    page++
                }

                // 2. Traer episodios vistos desde Firestore
                val watchedSnapshot = FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(userId)
                    .collection("watchedEpisodes")
                    .get()
                    .await()

                // Firestore almacena id como string, convertimos a Int
                val watchedIds = watchedSnapshot.documents.mapNotNull { doc ->
                    doc.id.toIntOrNull()
                }

                Log.d("EpisodeVM", "Vistos en Firestore: $watchedIds")

                // 3. Marcar como vistos solo los que están en Firestore
                val syncedEpisodes = allEpisodes.map { episode ->
                    episode.copy(
                        watched = watchedIds.contains(episode.id)
                    )
                }

                // 4. Actualizar LiveData
                _episodes.value = syncedEpisodes

            } catch (e: Exception) {
                _episodes.value = emptyList()
                _error.value = "Error al cargar episodios: ${e.message}"
                Log.e("EpisodeVM", "Error cargando episodios", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}
