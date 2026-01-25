package dam.pmdm.portalwatch.model

data class CharacterResponse(
    val info: CharacterInfo,
    val results: List<Characters>
)