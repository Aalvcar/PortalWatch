package dam.pmdm.portalwatch.api

import dam.pmdm.portalwatch.model.CharacterResponse
import dam.pmdm.portalwatch.model.EpisodeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RMApiService {

    @GET("episode")
    suspend fun getAllEpisodes(): EpisodeResponse

    @GET("episode")
    suspend fun getNextAllEpisodes(@Query("page") page: Int): EpisodeResponse

    @GET("character")
    suspend fun getCharacters(): CharacterResponse


}