package dam.pmdm.portalwatch.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dam.pmdm.portalwatch.api.RetrofitInstance
import dam.pmdm.portalwatch.model.Episode
import kotlinx.coroutines.launch

class EpisodeDetailViewModel : ViewModel() {

    private val _episode = MutableLiveData<Episode?>()
    val episode: LiveData<Episode?> = _episode

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadEpisode(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val response = RetrofitInstance.api.getEpisodeById(id) // ✨ necesitamos esta función en tu API
                _episode.value = response
            } catch (e: Exception) {
                _error.value = "Error al cargar el episodio"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
