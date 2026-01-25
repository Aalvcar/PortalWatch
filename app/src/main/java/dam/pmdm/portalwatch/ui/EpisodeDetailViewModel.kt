package dam.pmdm.portalwatch.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dam.pmdm.portalwatch.api.RetrofitInstance
import dam.pmdm.portalwatch.model.Episode
import kotlinx.coroutines.launch
import dam.pmdm.portalwatch.model.Characters
import kotlinx.coroutines.delay


class EpisodeDetailViewModel : ViewModel() {

    private val _episode = MutableLiveData<Episode?>()
    val episode: LiveData<Episode?> = _episode

    private val _characters = MutableLiveData<List<Characters>>()
    val characters: LiveData<List<Characters>> = _characters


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

    fun loadCharacters(characterUrls: List<String>) {
        viewModelScope.launch {
            val characterList = mutableListOf<Characters>()
            try {
                for (url in characterUrls) {
                    // Extraer el ID del personaje de la URL
                    val id = url.substringAfterLast("/").toInt()
                    val character = RetrofitInstance.api.getCharacterById(id)
                    characterList.add(character)
                }
                _characters.value = characterList
            } catch (e: Exception) {
                _characters.value = emptyList()
                _error.value = "Demasiadas peticiones a la API"
            }
        }
    }

}
