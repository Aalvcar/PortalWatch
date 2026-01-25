package dam.pmdm.portalwatch.api

import dam.pmdm.portalwatch.model.CharacterResponse
import dam.pmdm.portalwatch.model.Characters
import dam.pmdm.portalwatch.model.Episode
import dam.pmdm.portalwatch.model.EpisodeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RMApiService {

    @GET("episode")
    suspend fun getAllEpisodes(): EpisodeResponse

    @GET("episode")
    suspend fun getNextAllEpisodes(@Query("page") page: Int): EpisodeResponse

    @GET("character")
    suspend fun getCharacters(): CharacterResponse

    @GET("episode/{id}")
    suspend fun getEpisodeById(
        @Path("id") id: Int
    ): Episode

    @GET("character/{ids}")
    suspend fun getCharactersByIds(@Path("ids") ids: String): List<Characters>

}