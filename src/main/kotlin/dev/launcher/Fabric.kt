package dev.launcher

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

object Fabric {
    private const val META = "https://meta.fabricmc.net/v2"

    private val http = HttpClient(CIO) {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
    }

    @Serializable
    data class Profile(
        val id: String,
        val inheritsFrom: String? = null,
        val releaseChannel: String? = null,
        val mainClass: String? = null,
        val libraries: List<FabricLibrary> = emptyList(),
    )

    @Serializable
    data class FabricLibrary(
        val name: String,
        val url: String? = null,
        val sha1: String? = null,
        val size: Long? = null,
    )

    /** Latest stable loader version for a game version. */
    suspend fun latestLoader(gameVersion: String): String {
        val arr: JsonArray = http.get("$META/versions/loader/$gameVersion").body()
        val first = arr.firstOrNull() as? JsonObject ?: throw RuntimeException("No fabric loader for $gameVersion")
        val loaderObj = first["loader"] as? JsonObject
        return loaderObj?.get("version")?.jsonPrimitive?.content
            ?: first["version"]?.jsonPrimitive?.content
            ?: throw RuntimeException("Could not parse loader version")
    }

    suspend fun installerVersion(): String {
        val arr: JsonArray = http.get("$META/versions/installer").body()
        val first = arr.firstOrNull() as? JsonObject ?: throw RuntimeException("No fabric installer")
        return first["version"]?.jsonPrimitive?.content
            ?: throw RuntimeException("Could not parse installer version")
    }

    suspend fun profile(gameVersion: String, loaderVersion: String, installerVersion: String): Profile =
        http.get("$META/versions/loader/$gameVersion/$loaderVersion/$installerVersion").body()

    /** Convert fabric profile libraries into our Library model with downloadable artifacts. */
    fun toLibraries(profile: Profile): List<Library> = profile.libraries.mapNotNull { lib ->
        val parts = lib.name.split(":")
        if (parts.size < 3) return@mapNotNull null
        val group = parts[0].replace('.', '/')
        val artifact = parts[1]
        val version = parts[2]
        val classifier = parts.getOrNull(3)
        val suffix = if (classifier != null) "-$classifier" else ""
        val relPath = "$group/$artifact/$version/$artifact-$version$suffix.jar"
        val base = lib.url ?: "https://maven.fabricmc.net/"
        Library(
            name = lib.name,
            downloads = LibraryDownloads(
                artifact = Artifact(
                    path = relPath,
                    url = base + relPath,
                    sha1 = lib.sha1?.takeIf { it.isNotBlank() },
                    size = lib.size?.takeIf { it > 0 },
                )
            ),
        )
    }
}
