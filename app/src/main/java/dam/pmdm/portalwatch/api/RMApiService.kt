package dam.pmdm.portalwatch.api

import dam.pmdm.portalwatch.model.Character
import dam.pmdm.portalwatch.model.EpisodeResponse
import retrofit2.http.GET

interface RMApiService {

    @GET("episode")
    suspend fun getAllEpisodes(): EpisodeResponse

    @GET("character")
    suspend fun getCharacter(): Character


}