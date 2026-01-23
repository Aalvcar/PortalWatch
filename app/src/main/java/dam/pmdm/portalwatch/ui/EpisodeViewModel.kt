package dam.pmdm.portalwatch.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dam.pmdm.portalwatch.api.RetrofitInstance
import dam.pmdm.portalwatch.model.Episode
import kotlinx.coroutines.launch

class EpisodeViewModel : ViewModel() {

    private val _episodes = MutableLiveData<List<Episode>>()
    val episodes: LiveData<List<Episode>> = _episodes

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadEpisodes() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val allEpisodes = mutableListOf<Episode>()
                var page = 1
                var hasNext = true

                while (hasNext) {
                    val response = if (page == 1) {
                        RetrofitInstance.api.getAllEpisodes()
                    } else {
                        RetrofitInstance.api.getNextAllEpisodes(page)
                    }

                    // Para comprobar que todos se cargan sin problema
                    // primero llama a episode si va bien sigue llamando a episode page=2, =3... hasta que salga null
                    Log.d("EpisodeVM", "Página cargada: $page")
                    Log.d("EpisodeVM", "Episodios recibidos: ${response.results.size}")

                    allEpisodes.addAll(response.results)

                    hasNext = response.info.next != null
                    page++
                }
                // Muestro todos los episodios paara ver si se cargan, y los devuelvo todos juntos
                Log.d("EpisodeVM", "TOTAL episodios: ${allEpisodes.size}")
                _episodes.value = allEpisodes

            } catch (e: Exception) {
                Log.e("EpisodeVM", "Error", e)
                _episodes.value = emptyList()
                _error.value = "Error al cargar episodios"
            } finally {
                _isLoading.value = false
            }
        }
    }


}
