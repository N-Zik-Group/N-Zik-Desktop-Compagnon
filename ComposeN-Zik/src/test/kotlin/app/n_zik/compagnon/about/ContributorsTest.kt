package app.n_zik.compagnon.about

import java.io.File
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** Verifies the desktop's embedded contributor catalogs and the phone's About link conventions. */
class ContributorsTest {

    private val contributorsJson = File("src/main/resources/contributors.json")
    private val translatorsJson = File("src/main/resources/translators.json")

    @Test
    fun `the embedded developers parse from the real file`() {
        assertTrue(contributorsJson.isFile, "contributors.json is missing from the module")
        val payload = contributorsJson.readText()
        val expected = Json.parseToJsonElement(payload).jsonArray.associate { entry ->
            val developer = entry.jsonObject
            developer.getValue("login").jsonPrimitive.content to developer.getValue("contributions").jsonPrimitive.int
        }
        val developers = Contributors.parseDevelopers(payload)

        assertTrue(expected.isNotEmpty())
        assertEquals(expected.keys.sorted(), developers.map { it.username })
        developers.forEach { developer ->
            assertEquals(expected.getValue(developer.username), developer.contributions, developer.username)
        }
    }

    @Test
    fun `the embedded developers carry the phone fields`() {
        val developers = Contributors.parseDevelopers(contributorsJson.readText())
        val first = developers.first { it.username == "NEVARLeVrai" }
        assertEquals(63956787, first.id)
        assertTrue(first.url.startsWith("https://github.com/"))
        assertTrue(first.avatar.startsWith("https://avatars.githubusercontent.com/"))
        // The embedded data has no GitHub `name` field: the display name falls back to the login
        assertEquals(null, first.displayName)
    }

    @Test
    fun `the embedded bot entries parse with their handles from the apps urls`() {
        val developers = Contributors.parseDevelopers(contributorsJson.readText())
        val bot = developers.first { it.username == "dependabot[bot]" }
        assertEquals(49699333, bot.id)
        assertEquals("https://github.com/apps/dependabot", bot.url)
        assertEquals("dependabot", bot.handle)
        val actions = developers.first { it.username == "github-actions[bot]" }
        assertEquals(41898282, actions.id)
        assertEquals("https://github.com/apps/github-actions", actions.url)
        assertEquals("github-actions", actions.handle)
    }

    @Test
    fun `the embedded translators parse from the real file`() {
        assertTrue(translatorsJson.isFile, "translators.json is missing from the module")
        val payload = translatorsJson.readText()
        val expectedSize = Json.parseToJsonElement(payload).jsonArray.size
        val translators = Contributors.parseTranslators(payload)

        assertTrue(expectedSize > 0)
        assertEquals(expectedSize, translators.size)
        assertEquals(
            translators.map { it.displayName ?: it.username }.sorted(),
            translators.map { it.displayName ?: it.username },
        )
        // Every entry carries a display name (the embedded data has no nulls)
        assertTrue(translators.all { it.displayName != null })
    }

    @Test
    fun `the owner entry carries the crowdin profile and the bulk-imported languages`() {
        val translators = Contributors.parseTranslators(translatorsJson.readText())
        val owner = translators.first { it.username == "NEVARLeVrai" }
        assertEquals("NΞVΛR", owner.displayName)
        assertTrue(owner.languages.contains("French"))
        assertTrue(owner.languages.contains("German"))
        assertTrue(owner.languages.contains("Italian"))
        assertTrue(owner.languages.contains("Turkish"))
        assertEquals("https://crowdin.com/profile/NEVARLeVrai", owner.profileUrl)
        assertTrue((owner.avatarUrl ?: "").startsWith("https://crowdin-static."))
    }

    @Test
    fun `a corrupt payload yields an empty list without throwing`() {
        // The phone's behaviour: a read/parse failure logs and the section stays empty
        assertTrue(Contributors.parseDevelopers("not a json array").isEmpty())
        assertTrue(Contributors.parseTranslators("{ broken: ").isEmpty())
        assertTrue(Contributors.parseDevelopers("").isEmpty())
        assertTrue(Contributors.parseTranslators("[]").isEmpty())
    }

    @Test
    fun `the about links point at the desktop repo`() {
        assertEquals("https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon", AboutLinks.DESKTOP_REPO_URL)
        assertEquals("https://github.com/N-Zik-Group", AboutLinks.REPO_OWNER_URL)
        // The phone's issue-template paths, on the DESKTOP repo
        assertEquals(
            "https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/issues/new?assignees=&labels=bug&template=bug_report.yaml",
            AboutLinks.issueUrl("bug"),
        )
        assertEquals(
            "https://github.com/N-Zik-Group/N-Zik-Desktop-Compagnon/issues/new?assignees=&labels=feature_request&template=feature_request.yaml",
            AboutLinks.issueUrl("feature"),
        )
    }
}
