package com.example.data.model

sealed class Screen {
    data object Splash : Screen()
    data object MainMenu : Screen()
    data object Profile : Screen()
    data object Guide : Screen()
    data object About : Screen()
    data object Materials : Screen()
    data object Pretest : Screen()
    data object WorldMap : Screen()
    data class LevelCase(val levelId: Int) : Screen()
    data object Posttest : Screen()
    data object Results : Screen()
}

enum class LogicalIndicator(
    val code: String,
    val label: String,
    val shortLabel: String,
    val description: String
) {
    IDENTIFY_PROBLEM(
        code = "IND-1",
        label = "Mengidentifikasi Masalah",
        shortLabel = "Identifikasi",
        description = "Memilah pernyataan, fakta kasus, dan unsur logika inti dari narasi investigasi."
    ),
    ANALYZE_INFO(
        code = "IND-2",
        label = "Menganalisis Informasi",
        shortLabel = "Analisis",
        description = "Menguraikan proposisi majemuk, hubungan antarklausa, dan kondisi nilai kebenaran."
    ),
    APPLY_RULES(
        code = "IND-3",
        label = "Menerapkan Aturan Logika",
        shortLabel = "Aturan Logika",
        description = "Menggunakan operator logika, tabel kebenaran, hukum ekuivalensi, dan aturan inferensi."
    ),
    DRAW_CONCLUSION(
        code = "IND-4",
        label = "Menarik Kesimpulan",
        shortLabel = "Kesimpulan",
        description = "Menurunkan konklusi sah dari premis-premis yang tersedia secara deduktif."
    ),
    EVALUATE_SOLUTION(
        code = "IND-5",
        label = "Mengevaluasi Solusi",
        shortLabel = "Evaluasi",
        description = "Memvalidasi keabsahan argumen, mendeteksi kontradiksi, dan mempertanggungjawabkan penalaran."
    )
}

data class PlayerProfile(
    val participantCode: String = "PGMI-DET-101",
    val aliasName: String = "Detektif Muda",
    val classGroup: String = "PGMI - Semester Awal",
    val createdAtIso: String = ""
)

data class EvidenceItem(
    val id: String,
    val levelId: Int,
    val title: String,
    val category: String,
    val summary: String,
    val logicClue: String,
    val symbolTag: String
)

enum class HotspotIconType {
    DOCUMENT,
    LOCK,
    BOOK,
    LAMP,
    TERMINAL,
    CRYSTAL,
    ARCHIVE,
    SCALE
}

data class RoomHotspot(
    val id: String,
    val title: String,
    val relX: Float,
    val relY: Float,
    val iconType: HotspotIconType,
    val discoveryText: String,
    val evidenceId: String? = null
)

data class CharacterDialog(
    val characterName: String,
    val role: String,
    val portraitId: String,
    val quote: String,
    val clueSummary: String,
    val formulaTip: String
)

sealed class ChallengeStep {
    abstract val id: String
    abstract val title: String
    abstract val gameplayModeLabel: String
    abstract val instruction: String
    abstract val indicator: LogicalIndicator
    abstract val hint: String
    abstract val explanation: String

    data class MultipleChoice(
        override val id: String,
        override val title: String,
        override val gameplayModeLabel: String,
        override val instruction: String,
        val scenarioBox: String,
        val options: List<String>,
        val correctIndex: Int,
        override val indicator: LogicalIndicator,
        override val hint: String,
        override val explanation: String
    ) : ChallengeStep()

    data class CategoryMatching(
        override val id: String,
        override val title: String,
        override val gameplayModeLabel: String,
        override val instruction: String,
        val categories: List<String>,
        val items: List<String>,
        val correctCategoryIndexPerItem: List<Int>,
        override val indicator: LogicalIndicator,
        override val hint: String,
        override val explanation: String
    ) : ChallengeStep()

    data class TruthTablePuzzle(
        override val id: String,
        override val title: String,
        override val gameplayModeLabel: String,
        override val instruction: String,
        val headers: List<String>,
        val fixedColumnsCount: Int,
        val rows: List<List<String>>, // editable cells use expected values in expectedAnswers
        val expectedEditableValues: List<List<String>>, // e.g. [["B"], ["S"], ["B"], ["B"]]
        override val indicator: LogicalIndicator,
        override val hint: String,
        override val explanation: String
    ) : ChallengeStep()

    data class ChainOrdering(
        override val id: String,
        override val title: String,
        override val gameplayModeLabel: String,
        override val instruction: String,
        val contextPremises: List<String>,
        val stepSlots: List<String>,
        val candidateCards: List<String>,
        val expectedOrderIndices: List<Int>,
        override val indicator: LogicalIndicator,
        override val hint: String,
        override val explanation: String
    ) : ChallengeStep()

    data class OpenReasoning(
        override val id: String,
        override val title: String,
        override val gameplayModeLabel: String,
        override val instruction: String,
        val caseSummary: String,
        val guidingQuestions: List<String>,
        val requiredKeywords: List<String>,
        val minCharacters: Int = 35,
        override val indicator: LogicalIndicator,
        override val hint: String,
        override val explanation: String
    ) : ChallengeStep()
}

data class LevelDefinition(
    val id: Int,
    val codeName: String,
    val title: String,
    val subtitle: String,
    val topicTag: String,
    val storyIntro: String,
    val missionGoal: String,
    val mentorDialog: CharacterDialog,
    val hotspots: List<RoomHotspot>,
    val evidenceList: List<EvidenceItem>,
    val steps: List<ChallengeStep>,
    val rewardTitle: String,
    val rewardXp: Int,
    val isFinalMystery: Boolean = false
)

data class MaterialTopic(
    val id: String,
    val order: Int,
    val title: String,
    val symbolBadge: String,
    val definition: String,
    val symbolsGuide: List<Pair<String, String>>,
    val formulas: List<String>,
    val rules: List<String>,
    val exampleCase: String,
    val miniPracticeQuestion: String,
    val miniPracticeOptions: List<String>,
    val miniPracticeCorrectIndex: Int,
    val miniPracticeExplanation: String
)

data class AssessmentQuestion(
    val id: Int,
    val questionText: String,
    val contextBlock: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val indicator: LogicalIndicator,
    val topicTag: String
)

data class AssessmentResult(
    val completed: Boolean = false,
    val scorePercent: Int = 0,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val durationSeconds: Int = 0,
    val timestampIso: String = "",
    val selectedAnswers: Map<Int, Int> = emptyMap()
)

data class LevelProgress(
    val levelId: Int,
    val unlocked: Boolean = false,
    val completed: Boolean = false,
    val bestScore: Int = 0,
    val earnedXp: Int = 0,
    val stars: Int = 0,
    val completionSeconds: Int = 0,
    val discoveredHotspots: Set<String> = emptySet(),
    val discoveredEvidenceIds: Set<String> = emptySet(),
    val talkedToWitness: Boolean = false,
    val completedStepIndices: Set<Int> = emptySet(),
    val scratchpadNote: String = "",
    val finalReasoningText: String = ""
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val badgeCode: String,
    val unlocked: Boolean = false
)

data class JournalEntry(
    val timestampLabel: String,
    val levelId: Int,
    val title: String,
    val detail: String
)

data class GameState(
    val profile: PlayerProfile = PlayerProfile(),
    val totalGameScore: Int = 0,
    val totalXp: Int = 0,
    val lives: Int = 3,
    val maxLives: Int = 3,
    val hintsUsed: Int = 0,
    val totalCorrectSteps: Int = 0,
    val totalWrongSteps: Int = 0,
    val totalPlaySeconds: Int = 0,
    val pretestResult: AssessmentResult = AssessmentResult(),
    val posttestResult: AssessmentResult = AssessmentResult(),
    val pretestDraftAnswers: Map<Int, Int> = emptyMap(),
    val posttestDraftAnswers: Map<Int, Int> = emptyMap(),
    val pretestElapsedSeconds: Int = 0,
    val posttestElapsedSeconds: Int = 0,
    val levelProgress: Map<Int, LevelProgress> = (1..8).associateWith { id ->
        LevelProgress(levelId = id, unlocked = (id == 1))
    },
    val achievements: List<Achievement> = emptyList(),
    val journalEntries: List<JournalEntry> = emptyList(),
    val storageNoticeAcknowledged: Boolean = false,
    val musicEnabled: Boolean = true,
    val sfxEnabled: Boolean = true,
    val musicVolume: Float = 0.6f
)
