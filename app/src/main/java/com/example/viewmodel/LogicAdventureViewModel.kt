package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundManager
import com.example.data.content.AssessmentRepository
import com.example.data.content.LevelsRepository
import com.example.data.model.AssessmentQuestion
import com.example.data.model.AssessmentResult
import com.example.data.model.GameState
import com.example.data.model.JournalEntry
import com.example.data.model.LevelProgress
import com.example.data.model.Screen
import com.example.data.storage.LocalStorageManager
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LogicAdventureViewModel(application: Application) : AndroidViewModel(application) {

    private val storage = LocalStorageManager(application)
    private val soundManager = SoundManager(application)

    private val _gameState = MutableStateFlow(storage.loadGameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _backStack = MutableStateFlow<List<Screen>>(listOf(Screen.Splash))
    val currentScreen: Screen
        get() = _backStack.value.lastOrNull() ?: Screen.MainMenu

    private val _screenState = MutableStateFlow<Screen>(Screen.Splash)
    val screenState: StateFlow<Screen> = _screenState.asStateFlow()

    private val _storageWarning = MutableStateFlow(storage.lastStorageWarning)
    val storageWarning: StateFlow<String?> = _storageWarning.asStateFlow()

    private var timerJob: Job? = null

    init {
        syncAudioSettings(_gameState.value, _screenState.value)
    }

    private fun syncAudioSettings(state: GameState, screen: Screen) {
        val duck = screen is Screen.Pretest || screen is Screen.Posttest
        soundManager.applySettings(
            musicOn = state.musicEnabled,
            sfxOn = state.sfxEnabled,
            volume = state.musicVolume,
            duckForAssessment = duck
        )
    }

    fun setAppForeground(foreground: Boolean) {
        soundManager.onForegroundChanged(foreground)
    }

    fun toggleMusic() {
        updateAndPersist { it.copy(musicEnabled = !it.musicEnabled) }
    }

    fun toggleSfx() {
        updateAndPersist { it.copy(sfxEnabled = !it.sfxEnabled) }
    }

    fun setMusicVolume(volume: Float) {
        updateAndPersist { it.copy(musicVolume = volume.coerceIn(0f, 1f)) }
    }

    fun playClickSfx() {
        soundManager.playClick()
    }

    fun playCorrectSfx() {
        soundManager.playCorrect()
    }

    fun playWrongSfx() {
        soundManager.playWrong()
    }

    private fun updateAndPersist(transform: (GameState) -> GameState) {
        _gameState.update { current ->
            val updated = evaluateAchievements(transform(current))
            storage.saveGameState(updated)
            _storageWarning.value = storage.lastStorageWarning
            syncAudioSettings(updated, _screenState.value)
            updated
        }
    }

    fun navigateTo(screen: Screen, clearHistoryToMenu: Boolean = false) {
        val currentStack = _backStack.value
        val nextStack = when {
            screen == Screen.MainMenu -> listOf(Screen.MainMenu)
            clearHistoryToMenu -> listOf(Screen.MainMenu, screen)
            currentStack.lastOrNull() == screen -> currentStack
            else -> currentStack + screen
        }
        _backStack.value = nextStack
        _screenState.value = nextStack.last()
        syncAudioSettings(_gameState.value, nextStack.last())
        manageTimersForScreen(nextStack.last())
    }

    fun navigateBack(): Boolean {
        val currentStack = _backStack.value
        return if (currentStack.size > 1) {
            val popped = currentStack.dropLast(1)
            val next = if (popped.lastOrNull() == Screen.Splash) listOf(Screen.MainMenu) else popped
            _backStack.value = next
            _screenState.value = next.last()
            syncAudioSettings(_gameState.value, next.last())
            manageTimersForScreen(next.last())
            true
        } else {
            false
        }
    }

    private fun manageTimersForScreen(screen: Screen) {
        timerJob?.cancel()
        when (screen) {
            is Screen.Pretest -> {
                if (!_gameState.value.pretestResult.completed) {
                    timerJob = viewModelScope.launch {
                        while (true) {
                            delay(1000L)
                            updateAndPersist { it.copy(pretestElapsedSeconds = it.pretestElapsedSeconds + 1) }
                        }
                    }
                }
            }
            is Screen.Posttest -> {
                if (!_gameState.value.posttestResult.completed) {
                    timerJob = viewModelScope.launch {
                        while (true) {
                            delay(1000L)
                            updateAndPersist { it.copy(posttestElapsedSeconds = it.posttestElapsedSeconds + 1) }
                        }
                    }
                }
            }
            is Screen.LevelCase -> {
                timerJob = viewModelScope.launch {
                    while (true) {
                        delay(1000L)
                        updateAndPersist { state ->
                            val lp = state.levelProgress[screen.levelId] ?: LevelProgress(screen.levelId)
                            val updatedLp = if (!lp.completed) {
                                lp.copy(completionSeconds = lp.completionSeconds + 1)
                            } else lp
                            state.copy(
                                totalPlaySeconds = state.totalPlaySeconds + 1,
                                levelProgress = state.levelProgress + (screen.levelId to updatedLp)
                            )
                        }
                    }
                }
            }
            else -> Unit
        }
    }

    fun updateProfile(participantCode: String, aliasName: String, classGroup: String) {
        updateAndPersist { state ->
            state.copy(
                profile = state.profile.copy(
                    participantCode = participantCode.trim().ifBlank { "PGMI-DET-101" },
                    aliasName = aliasName.trim().ifBlank { "Detektif Muda" },
                    classGroup = classGroup.trim().ifBlank { "PGMI - Logika Matematika" }
                )
            )
        }
    }

    fun acknowledgeStorageNotice() {
        updateAndPersist { it.copy(storageNoticeAcknowledged = true) }
    }

    fun discoverHotspot(levelId: Int, hotspotId: String) {
        val level = LevelsRepository.levels.find { it.id == levelId } ?: return
        val hotspot = level.hotspots.find { it.id == hotspotId } ?: return
        val evidence = hotspot.evidenceId?.let { evId -> level.evidenceList.find { it.id == evId } }

        soundManager.playClueDiscovered()

        updateAndPersist { state ->
            val lp = state.levelProgress[levelId] ?: LevelProgress(levelId, unlocked = true)
            val isNewHotspot = !lp.discoveredHotspots.contains(hotspotId)
            val newHotspots = lp.discoveredHotspots + hotspotId
            val newEvidence = if (evidence != null) lp.discoveredEvidenceIds + evidence.id else lp.discoveredEvidenceIds

            val updatedJournal = if (isNewHotspot) {
                state.journalEntries + JournalEntry(
                    timestampLabel = LocalStorageManager.currentTimeShort(),
                    levelId = levelId,
                    title = "Temuan ${level.codeName}: ${hotspot.title}",
                    detail = hotspot.discoveryText
                )
            } else {
                state.journalEntries
            }

            val bonusScore = if (isNewHotspot) 15 else 0
            val bonusXp = if (isNewHotspot) 10 else 0

            state.copy(
                totalGameScore = state.totalGameScore + bonusScore,
                totalXp = state.totalXp + bonusXp,
                levelProgress = state.levelProgress + (levelId to lp.copy(
                    discoveredHotspots = newHotspots,
                    discoveredEvidenceIds = newEvidence
                )),
                journalEntries = updatedJournal
            )
        }
    }

    fun markWitnessTalked(levelId: Int) {
        val level = LevelsRepository.levels.find { it.id == levelId } ?: return
        updateAndPersist { state ->
            val lp = state.levelProgress[levelId] ?: LevelProgress(levelId, unlocked = true)
            if (lp.talkedToWitness) return@updateAndPersist state
            state.copy(
                totalGameScore = state.totalGameScore + 10,
                totalXp = state.totalXp + 10,
                levelProgress = state.levelProgress + (levelId to lp.copy(talkedToWitness = true)),
                journalEntries = state.journalEntries + JournalEntry(
                    timestampLabel = LocalStorageManager.currentTimeShort(),
                    levelId = levelId,
                    title = "Kesaksian ${level.mentorDialog.characterName}",
                    detail = level.mentorDialog.clueSummary
                )
            )
        }
    }

    fun updateScratchpad(levelId: Int, note: String) {
        updateAndPersist { state ->
            val lp = state.levelProgress[levelId] ?: LevelProgress(levelId, unlocked = true)
            state.copy(
                levelProgress = state.levelProgress + (levelId to lp.copy(scratchpadNote = note))
            )
        }
    }

    fun useHint(): Boolean {
        updateAndPersist { state ->
            state.copy(
                hintsUsed = state.hintsUsed + 1,
                totalGameScore = (state.totalGameScore - 15).coerceAtLeast(0)
            )
        }
        return true
    }

    fun recordStepResult(
        levelId: Int,
        stepIndex: Int,
        isCorrect: Boolean,
        usedHintInLevel: Boolean,
        reasoningText: String? = null
    ) {
        val level = LevelsRepository.levels.find { it.id == levelId } ?: return
        if (isCorrect) soundManager.playCorrect() else soundManager.playWrong()
        updateAndPersist { state ->
            val lp = state.levelProgress[levelId] ?: LevelProgress(levelId, unlocked = true)
            if (!isCorrect) {
                val newLives = (state.lives - 1).coerceAtLeast(0)
                return@updateAndPersist state.copy(
                    lives = newLives,
                    totalWrongSteps = state.totalWrongSteps + 1
                )
            }

            val alreadyDone = lp.completedStepIndices.contains(stepIndex)
            val newCompletedSteps = lp.completedStepIndices + stepIndex
            val allStepsDone = newCompletedSteps.size >= level.steps.size

            val stepScore = if (alreadyDone) 0 else 50
            val stepXp = if (alreadyDone) 0 else 25
            val completionBonusScore = if (allStepsDone && !lp.completed) 100 else 0
            val completionBonusXp = if (allStepsDone && !lp.completed) level.rewardXp else 0

            val starsEarned = when {
                !allStepsDone -> lp.stars
                state.lives >= 3 && !usedHintInLevel -> 3
                state.lives >= 2 -> 2
                else -> 1
            }.coerceAtLeast(lp.stars)

            val updatedLp = lp.copy(
                completed = lp.completed || allStepsDone,
                completedStepIndices = newCompletedSteps,
                bestScore = maxOf(lp.bestScore, lp.bestScore + stepScore + completionBonusScore),
                earnedXp = maxOf(lp.earnedXp, lp.earnedXp + stepXp + completionBonusXp),
                stars = starsEarned,
                finalReasoningText = reasoningText ?: lp.finalReasoningText
            )

            val updatedMap = state.levelProgress.toMutableMap()
            updatedMap[levelId] = updatedLp
            if (allStepsDone && levelId < 8) {
                val nextLp = updatedMap[levelId + 1] ?: LevelProgress(levelId + 1)
                updatedMap[levelId + 1] = nextLp.copy(unlocked = true)
            }

            val updatedJournal = if (allStepsDone && !lp.completed) {
                state.journalEntries + JournalEntry(
                    timestampLabel = LocalStorageManager.currentTimeShort(),
                    levelId = levelId,
                    title = "Kasus Terpecahkan: ${level.title}",
                    detail = "Berhasil meraih lencana '${level.rewardTitle}'."
                )
            } else state.journalEntries

            val nextAchievements = if (allStepsDone && !usedHintInLevel) {
                state.achievements.map {
                    if (it.id == "ach_no_hint_case") it.copy(unlocked = true) else it
                }
            } else state.achievements

            state.copy(
                totalGameScore = state.totalGameScore + stepScore + completionBonusScore,
                totalXp = state.totalXp + stepXp + completionBonusXp,
                totalCorrectSteps = if (alreadyDone) state.totalCorrectSteps else state.totalCorrectSteps + 1,
                levelProgress = updatedMap,
                achievements = nextAchievements,
                journalEntries = updatedJournal
            )
        }
    }

    fun restartLevelAfterGameOver(levelId: Int) {
        updateAndPersist { state ->
            val lp = state.levelProgress[levelId] ?: LevelProgress(levelId, unlocked = true)
            state.copy(
                lives = state.maxLives,
                levelProgress = state.levelProgress + (levelId to lp.copy(
                    completedStepIndices = emptySet()
                ))
            )
        }
    }

    fun restoreFullLives() {
        updateAndPersist { it.copy(lives = it.maxLives) }
    }

    fun selectAssessmentAnswer(isPosttest: Boolean, questionId: Int, optionIndex: Int) {
        updateAndPersist { state ->
            if (isPosttest) {
                if (state.posttestResult.completed) return@updateAndPersist state
                state.copy(posttestDraftAnswers = state.posttestDraftAnswers + (questionId to optionIndex))
            } else {
                if (state.pretestResult.completed) return@updateAndPersist state
                state.copy(pretestDraftAnswers = state.pretestDraftAnswers + (questionId to optionIndex))
            }
        }
    }

    fun submitAssessment(isPosttest: Boolean) {
        val questions: List<AssessmentQuestion> = if (isPosttest) {
            AssessmentRepository.posttestQuestions
        } else {
            AssessmentRepository.pretestQuestions
        }

        timerJob?.cancel()
        updateAndPersist { state ->
            val answers = if (isPosttest) state.posttestDraftAnswers else state.pretestDraftAnswers
            val elapsed = if (isPosttest) state.posttestElapsedSeconds else state.pretestElapsedSeconds
            var correct = 0
            questions.forEach { q ->
                if (answers[q.id] == q.correctIndex) correct++
            }
            val wrong = questions.size - correct
            val scorePercent = ((correct * 100f) / questions.size).toInt()
            val result = AssessmentResult(
                completed = true,
                scorePercent = scorePercent,
                correctCount = correct,
                wrongCount = wrong,
                durationSeconds = elapsed,
                timestampIso = LocalStorageManager.currentIsoTimestamp(),
                selectedAnswers = answers
            )
            if (isPosttest) {
                state.copy(posttestResult = result)
            } else {
                state.copy(pretestResult = result)
            }
        }
    }

    fun generateCsvContent(): String = LocalStorageManager.generateResearchCsv(_gameState.value)

    fun resetAllProgress() {
        timerJob?.cancel()
        val fresh = storage.clearAll()
        _gameState.value = fresh
        _storageWarning.value = storage.lastStorageWarning
    }

    private fun evaluateAchievements(state: GameState): GameState {
        val totalEvidenceFound = state.levelProgress.values.sumOf { it.discoveredEvidenceIds.size }
        val completedCount = state.levelProgress.values.count { it.completed }
        val finalDone = state.levelProgress[8]?.completed == true

        val updatedAchievements = state.achievements.map { ach ->
            val unlocked = when (ach.id) {
                "ach_first_clue" -> ach.unlocked || totalEvidenceFound >= 1
                "ach_pretest" -> ach.unlocked || state.pretestResult.completed
                "ach_halfway" -> ach.unlocked || completedCount >= 4
                "ach_crystal_restored" -> ach.unlocked || finalDone
                "ach_posttest" -> ach.unlocked || state.posttestResult.completed
                else -> ach.unlocked
            }
            ach.copy(unlocked = unlocked)
        }
        return state.copy(achievements = updatedAchievements)
    }

    override fun onCleared() {
        timerJob?.cancel()
        soundManager.release()
        super.onCleared()
    }
}
