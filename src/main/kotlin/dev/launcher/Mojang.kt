package dev.launcher

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull

val json = Json { ignoreUnknownKeys = true }

@Serializable
data class LatestVersions(val release: String, val snapshot: String)

@Serializable
data class VersionRef(
    val id: String,
    val type: String,
    val url: String,
    val time: String = "",
    val releaseTime: String = "",
)

@Serializable
data class VersionManifest(
    val latest: LatestVersions,
    val versions: List<VersionRef>,
)

@Serializable
data class VersionJson(
    val id: String,
    val mainClass: String? = null,
    val minecraftArguments: String? = null,
    val arguments: JsonObject? = null,
    val assetIndex: AssetIndexRef? = null,
    val assets: String = "legacy",
    val downloads: VersionDownloads? = null,
    val libraries: List<Library> = emptyList(),
    val javaVersion: JavaVersionInfo? = null,
    val type: String = "release",
)

@Serializable
data class JavaVersionInfo(val component: String, val majorVersion: Int)

@Serializable
data class VersionDownloads(
    val client: DownloadMeta? = null,
    val server: DownloadMeta? = null,
)

@Serializable
data class AssetIndexRef(val id: String, val url: String, val sha1: String = "", val size: Long = 0)

@Serializable
data class DownloadMeta(val sha1: String, val size: Long, val url: String)

@Serializable
data class Library(
    val name: String,
    val downloads: LibraryDownloads? = null,
    val rules: List<Rule>? = null,
    val natives: Map<String, String>? = null,
    val extract: ExtractInfo? = null,
)

@Serializable
data class LibraryDownloads(
    val artifact: Artifact? = null,
    val classifiers: Map<String, Artifact>? = null,
)

@Serializable
data class Artifact(val path: String, val url: String, val sha1: String? = null, val size: Long? = null)

@Serializable
data class ExtractInfo(val exclude: List<String> = emptyList())

@Serializable
data class Rule(
    val action: String,
    val os: OsRule? = null,
    val features: Map<String, JsonPrimitive>? = null,
)

@Serializable
data class OsRule(val name: String? = null, val version: String? = null, val arch: String? = null)

@Serializable
data class AssetIndex(
    val id: String = "",
    val objects: Map<String, AssetObject>,
)

@Serializable
data class AssetObject(val hash: String, val size: Long)

object Mojang {
    private const val MANIFEST_URL = "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json"
    private const val RESOURCE_BASE = "https://resources.download.minecraft.net"

    val http = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    suspend fun fetchManifest(): VersionManifest = http.get(MANIFEST_URL).body()

    suspend fun fetchVersion(id: String): VersionJson {
        val manifest = fetchManifest()
        val ref = manifest.versions.first { it.id == id }
        return http.get(ref.url).body()
    }

    suspend fun fetchVersionByUrl(url: String): VersionJson = http.get(url).body()

    suspend fun fetchAssetIndex(ref: AssetIndexRef): AssetIndex = http.get(ref.url).body()

    fun resourceUrl(hash: String): String = "$RESOURCE_BASE/${hash.substring(0, 2)}/$hash"
}
