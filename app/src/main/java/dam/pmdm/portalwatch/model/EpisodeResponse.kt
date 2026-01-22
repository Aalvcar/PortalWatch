package dam.pmdm.portalwatch.model

data class EpisodeResponse(
    val info: EpisodeInfo,
    val results: List<Episode>
)
