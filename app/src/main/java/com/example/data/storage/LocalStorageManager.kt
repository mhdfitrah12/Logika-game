package com.example.data.storage

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.Achievement
import com.example.data.model.AssessmentResult
import com.example.data.model.GameState
import com.example.data.model.JournalEntry
import com.example.data.model.LevelProgress
import com.example.data.model.PlayerProfile
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LocalStorageManager(context: Context) {

    private val prefsName = "logic_adventure_local_store"
    private val stateKey = "game_state_v1"

    // In-memory fallback so restricted storage never causes blank screen or crash
    private val memoryFallback = mutableMapOf<String, String>()

    private val prefs: SharedPreferences? = try {
        context.applicationContext.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
    } catch (_: Throwable) {
        null
    }

    var lastStorageWarning: String? = null
        private set

    fun saveGameState(state: GameState) {
        val serialized = try {
            encodeGameState(state)
        } catch (_: Throwable) {
            return
        }

        memoryFallback[stateKey] = serialized
        try {
            prefs?.edit()?.putString(stateKey, serialized)?.apply()
            lastStorageWarning = null
        } catch (t: Throwable) {
            lastStorageWarning = "Penyimpanan lokal perangkat terbatas; progres disimpan sementara di memori sesi."
        }
    }

    fun loadGameState(): GameState {
        val raw = try {
            prefs?.getString(stateKey, null) ?: memoryFallback[stateKey]
        } catch (_: Throwable) {
            lastStorageWarning = "Gagal membaca penyimpanan lokal; menggunakan memori sesi."
            memoryFallback[stateKey]
        }

        if (raw.isNullOrBlank()) {
            return createInitialState()
        }

        return try {
            decodeGameState(raw)
        } catch (_: Throwable) {
            createInitialState()
        }
    }

    fun clearAll(): GameState {
        memoryFallback.remove(stateKey)
        try {
            prefs?.edit()?.remove(stateKey)?.apply()
        } catch (_: Throwable) {
            // Safe ignore with fallback
        }
        return createInitialState()
    }

    fun createInitialState(): GameState {
        val nowIso = currentIsoTimestamp()
        val randomCode = "PGMI-${(1000..9999).random()}"
        return GameState(
            profile = PlayerProfile(
                participantCode = randomCode,
                aliasName = "Detektif Muda",
                classGroup = "PGMI - Logika Matematika",
                createdAtIso = nowIso
            ),
            achievements = defaultAchievements(),
            journalEntries = listOf(
                JournalEntry(
                    timestampLabel = currentTimeShort(),
                    levelId = 0,
                    title = "Penugasan Dimulai",
                    detail = "Anda dipanggil ke Logic Academy untuk menyelidiki hilangnya The Logic Crystal."
                )
            )
        )
    }

    private fun encodeGameState(state: GameState): String {
        val root = JSONObject()
        root.put("profile", JSONObject().apply {
            put("participantCode", state.profile.participantCode)
            put("aliasName", state.profile.aliasName)
            put("classGroup", state.profile.classGroup)
            put("createdAtIso", state.profile.createdAtIso)
        })
        root.put("totalGameScore", state.totalGameScore)
        root.put("totalXp", state.totalXp)
        root.put("lives", state.lives)
        root.put("maxLives", state.maxLives)
        root.put("hintsUsed", state.hintsUsed)
        root.put("totalCorrectSteps", state.totalCorrectSteps)
        root.put("totalWrongSteps", state.totalWrongSteps)
        root.put("totalPlaySeconds", state.totalPlaySeconds)
        root.put("pretestElapsedSeconds", state.pretestElapsedSeconds)
        root.put("posttestElapsedSeconds", state.posttestElapsedSeconds)
        root.put("storageNoticeAcknowledged", state.storageNoticeAcknowledged)
        root.put("musicEnabled", state.musicEnabled)
        root.put("sfxEnabled", state.sfxEnabled)
        root.put("musicVolume", state.musicVolume.toDouble())

        root.put("pretestResult", encodeAssessmentResult(state.pretestResult))
        root.put("posttestResult", encodeAssessmentResult(state.posttestResult))
        root.put("pretestDraftAnswers", encodeIntMap(state.pretestDraftAnswers))
        root.put("posttestDraftAnswers", encodeIntMap(state.posttestDraftAnswers))

        val levelsObj = JSONObject()
        state.levelProgress.forEach { (id, lp) ->
            levelsObj.put(id.toString(), JSONObject().apply {
                put("levelId", lp.levelId)
                put("unlocked", lp.unlocked)
                put("completed", lp.completed)
                put("bestScore", lp.bestScore)
                put("earnedXp", lp.earnedXp)
                put("stars", lp.stars)
                put("completionSeconds", lp.completionSeconds)
                put("discoveredHotspots", JSONArray(lp.discoveredHotspots.toList()))
                put("discoveredEvidenceIds", JSONArray(lp.discoveredEvidenceIds.toList()))
                put("talkedToWitness", lp.talkedToWitness)
                put("completedStepIndices", JSONArray(lp.completedStepIndices.toList()))
                put("scratchpadNote", lp.scratchpadNote)
                put("finalReasoningText", lp.finalReasoningText)
            })
        }
        root.put("levelProgress", levelsObj)

        val achArr = JSONArray()
        state.achievements.forEach { ach ->
            achArr.put(JSONObject().apply {
                put("id", ach.id)
                put("title", ach.title)
                put("description", ach.description)
                put("badgeCode", ach.badgeCode)
                put("unlocked", ach.unlocked)
            })
        }
        root.put("achievements", achArr)

        val journalArr = JSONArray()
        state.journalEntries.takeLast(80).forEach { entry ->
            journalArr.put(JSONObject().apply {
                put("timestampLabel", entry.timestampLabel)
                put("levelId", entry.levelId)
                put("title", entry.title)
                put("detail", entry.detail)
            })
        }
        root.put("journalEntries", journalArr)

        return root.toString()
    }

    private fun decodeGameState(raw: String): GameState {
        val root = JSONObject(raw)
        val pObj = root.optJSONObject("profile") ?: JSONObject()
        val profile = PlayerProfile(
            participantCode = pObj.optString("participantCode", "PGMI-DET-101"),
            aliasName = pObj.optString("aliasName", "Detektif Muda"),
            classGroup = pObj.optString("classGroup", "PGMI - Logika Matematika"),
            createdAtIso = pObj.optString("createdAtIso", currentIsoTimestamp())
        )

        val levelProgress = (1..8).associateWith { id ->
            val lObj = root.optJSONObject("levelProgress")?.optJSONObject(id.toString())
            if (lObj == null) {
                LevelProgress(levelId = id, unlocked = (id == 1))
            } else {
                LevelProgress(
                    levelId = lObj.optInt("levelId", id),
                    unlocked = lObj.optBoolean("unlocked", id == 1),
                    completed = lObj.optBoolean("completed", false),
                    bestScore = lObj.optInt("bestScore", 0),
                    earnedXp = lObj.optInt("earnedXp", 0),
                    stars = lObj.optInt("stars", 0),
                    completionSeconds = lObj.optInt("completionSeconds", 0),
                    discoveredHotspots = jsonArrayToStringSet(lObj.optJSONArray("discoveredHotspots")),
                    discoveredEvidenceIds = jsonArrayToStringSet(lObj.optJSONArray("discoveredEvidenceIds")),
                    talkedToWitness = lObj.optBoolean("talkedToWitness", false),
                    completedStepIndices = jsonArrayToIntSet(lObj.optJSONArray("completedStepIndices")),
                    scratchpadNote = lObj.optString("scratchpadNote", ""),
                    finalReasoningText = lObj.optString("finalReasoningText", "")
                )
            }
        }

        val achArr = root.optJSONArray("achievements")
        val achievements = if (achArr != null && achArr.length() > 0) {
            val savedMap = mutableMapOf<String, Boolean>()
            for (i in 0 until achArr.length()) {
                val item = achArr.optJSONObject(i) ?: continue
                savedMap[item.optString("id")] = item.optBoolean("unlocked", false)
            }
            defaultAchievements().map { it.copy(unlocked = savedMap[it.id] ?: false) }
        } else {
            defaultAchievements()
        }

        val journalArr = root.optJSONArray("journalEntries")
        val journal = mutableListOf<JournalEntry>()
        if (journalArr != null) {
            for (i in 0 until journalArr.length()) {
                val item = journalArr.optJSONObject(i) ?: continue
                journal.add(
                    JournalEntry(
                        timestampLabel = item.optString("timestampLabel", ""),
                        levelId = item.optInt("levelId", 0),
                        title = item.optString("title", ""),
                        detail = item.optString("detail", "")
                    )
                )
            }
        }

        return GameState(
            profile = profile,
            totalGameScore = root.optInt("totalGameScore", 0),
            totalXp = root.optInt("totalXp", 0),
            lives = root.optInt("lives", 3).coerceIn(0, 3),
            maxLives = root.optInt("maxLives", 3),
            hintsUsed = root.optInt("hintsUsed", 0),
            totalCorrectSteps = root.optInt("totalCorrectSteps", 0),
            totalWrongSteps = root.optInt("totalWrongSteps", 0),
            totalPlaySeconds = root.optInt("totalPlaySeconds", 0),
            pretestResult = decodeAssessmentResult(root.optJSONObject("pretestResult")),
            posttestResult = decodeAssessmentResult(root.optJSONObject("posttestResult")),
            pretestDraftAnswers = decodeIntMap(root.optJSONObject("pretestDraftAnswers")),
            posttestDraftAnswers = decodeIntMap(root.optJSONObject("posttestDraftAnswers")),
            pretestElapsedSeconds = root.optInt("pretestElapsedSeconds", 0),
            posttestElapsedSeconds = root.optInt("posttestElapsedSeconds", 0),
            levelProgress = levelProgress,
            achievements = achievements,
            journalEntries = journal,
            storageNoticeAcknowledged = root.optBoolean("storageNoticeAcknowledged", false),
            musicEnabled = root.optBoolean("musicEnabled", true),
            sfxEnabled = root.optBoolean("sfxEnabled", true),
            musicVolume = root.optDouble("musicVolume", 0.6).toFloat().coerceIn(0f, 1f)
        )
    }

    private fun encodeAssessmentResult(res: AssessmentResult): JSONObject = JSONObject().apply {
        put("completed", res.completed)
        put("scorePercent", res.scorePercent)
        put("correctCount", res.correctCount)
        put("wrongCount", res.wrongCount)
        put("durationSeconds", res.durationSeconds)
        put("timestampIso", res.timestampIso)
        put("selectedAnswers", encodeIntMap(res.selectedAnswers))
    }

    private fun decodeAssessmentResult(obj: JSONObject?): AssessmentResult {
        if (obj == null) return AssessmentResult()
        return AssessmentResult(
            completed = obj.optBoolean("completed", false),
            scorePercent = obj.optInt("scorePercent", 0),
            correctCount = obj.optInt("correctCount", 0),
            wrongCount = obj.optInt("wrongCount", 0),
            durationSeconds = obj.optInt("durationSeconds", 0),
            timestampIso = obj.optString("timestampIso", ""),
            selectedAnswers = decodeIntMap(obj.optJSONObject("selectedAnswers"))
        )
    }

    private fun encodeIntMap(map: Map<Int, Int>): JSONObject = JSONObject().apply {
        map.forEach { (k, v) -> put(k.toString(), v) }
    }

    private fun decodeIntMap(obj: JSONObject?): Map<Int, Int> {
        if (obj == null) return emptyMap()
        val result = mutableMapOf<Int, Int>()
        obj.keys().forEach { key ->
            key.toIntOrNull()?.let { kInt ->
                result[kInt] = obj.optInt(key, -1)
            }
        }
        return result
    }

    private fun jsonArrayToStringSet(arr: JSONArray?): Set<String> {
        if (arr == null) return emptySet()
        val set = mutableSetOf<String>()
        for (i in 0 until arr.length()) {
            set.add(arr.optString(i))
        }
        return set
    }

    private fun jsonArrayToIntSet(arr: JSONArray?): Set<Int> {
        if (arr == null) return emptySet()
        val set = mutableSetOf<Int>()
        for (i in 0 until arr.length()) {
            set.add(arr.optInt(i))
        }
        return set
    }

    companion object {
        fun currentIsoTimestamp(): String {
            return SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        }

        fun currentTimeShort(): String {
            return SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        }

        fun defaultAchievements(): List<Achievement> = listOf(
            Achievement(
                id = "ach_first_clue",
                title = "Mata Elang Akademi",
                description = "Menemukan bukti investigasi pertama dari TKP.",
                badgeCode = "CLUE-01"
            ),
            Achievement(
                id = "ach_pretest",
                title = "Siap Mengukur Logika",
                description = "Menyelesaikan Pretest 20 soal dengan jujur.",
                badgeCode = "PRE-20"
            ),
            Achievement(
                id = "ach_halfway",
                title = "Penyelidik Madya",
                description = "Menuntaskan minimal 4 kasus misteri Logic Academy.",
                badgeCode = "CASE-04"
            ),
            Achievement(
                id = "ach_no_hint_case",
                title = "Penalaran Mandiri",
                description = "Menyelesaikan sebuah level investigasi tanpa menggunakan Hint.",
                badgeCode = "PURE-LOG"
            ),
            Achievement(
                id = "ach_crystal_restored",
                title = "Penjaga The Logic Crystal",
                description = "Menyelesaikan Level 8 (Final Mystery) dan memulihkan kristal suci.",
                badgeCode = "CRYSTAL"
            ),
            Achievement(
                id = "ach_posttest",
                title = "Sarjana Penalaran PGMI",
                description = "Menyelesaikan Posttest 20 soal untuk evaluasi capaian akhir.",
                badgeCode = "POST-20"
            )
        )

        fun generateResearchCsv(state: GameState): String {
            val completedLevelsCount = state.levelProgress.values.count { it.completed }
            val progressPercent = (completedLevelsCount * 100) / 8
            val prePostDiff = if (state.pretestResult.completed && state.posttestResult.completed) {
                (state.posttestResult.scorePercent - state.pretestResult.scorePercent).toString()
            } else {
                "N/A"
            }
            val finalReasoning = state.levelProgress[8]?.finalReasoningText ?: ""

            val headers = listOf(
                "kode_peserta",
                "nama_samaran",
                "kelas_kelompok",
                "tanggal_waktu_ekspor",
                "status_pretest",
                "nilai_pretest",
                "pretest_benar",
                "pretest_salah",
                "waktu_pretest_detik",
                "status_posttest",
                "nilai_posttest",
                "posttest_benar",
                "posttest_salah",
                "waktu_posttest_detik",
                "selisih_nilai_pre_post",
                "skor_permainan_game",
                "total_xp_game",
                "langkah_puzzle_benar",
                "langkah_puzzle_salah",
                "hint_digunakan",
                "jumlah_level_selesai",
                "progres_level_persen",
                "total_waktu_investigasi_detik",
                "penalaran_tertulis_final_mystery"
            )

            val row = listOf(
                state.profile.participantCode,
                state.profile.aliasName,
                state.profile.classGroup,
                currentIsoTimestamp(),
                if (state.pretestResult.completed) "Selesai" else "Belum",
                if (state.pretestResult.completed) state.pretestResult.scorePercent.toString() else "0",
                state.pretestResult.correctCount.toString(),
                state.pretestResult.wrongCount.toString(),
                state.pretestResult.durationSeconds.toString(),
                if (state.posttestResult.completed) "Selesai" else "Belum",
                if (state.posttestResult.completed) state.posttestResult.scorePercent.toString() else "0",
                state.posttestResult.correctCount.toString(),
                state.posttestResult.wrongCount.toString(),
                state.posttestResult.durationSeconds.toString(),
                prePostDiff,
                state.totalGameScore.toString(),
                state.totalXp.toString(),
                state.totalCorrectSteps.toString(),
                state.totalWrongSteps.toString(),
                state.hintsUsed.toString(),
                completedLevelsCount.toString(),
                progressPercent.toString(),
                state.totalPlaySeconds.toString(),
                finalReasoning.replace("\n", " ").trim()
            )

            return buildString {
                appendLine(headers.joinToString(",") { escapeCsvCell(it) })
                appendLine(row.joinToString(",") { escapeCsvCell(it) })
            }
        }

        private fun escapeCsvCell(value: String): String {
            val needsQuotes = value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")
            val escaped = value.replace("\"", "\"\"")
            return if (needsQuotes) "\"$escaped\"" else escaped
        }
    }
}
