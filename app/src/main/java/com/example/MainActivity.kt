package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.Screen
import com.example.ui.components.AudioControlsState
import com.example.ui.components.DetectiveJournalSheet
import com.example.ui.components.InvestigationBoardSheet
import com.example.ui.components.LocalAudioControls
import com.example.ui.components.MaterialsModalSheet
import com.example.ui.components.SafeErrorFallbackScreen
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AssessmentScreen
import com.example.ui.screens.GuideScreen
import com.example.ui.screens.LevelCaseScreen
import com.example.ui.screens.MainMenuScreen
import com.example.ui.screens.MaterialsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ResultsDashboardScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.WorldMapScreen
import com.example.ui.theme.LogicAdventureTheme
import com.example.viewmodel.LogicAdventureViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LogicAdventureTheme {
                LogicAdventureRoot()
            }
        }
    }
}

@Composable
fun LogicAdventureRoot(
    viewModel: LogicAdventureViewModel = viewModel()
) {
    var unexpectedError by remember { mutableStateOf<String?>(null) }

    if (unexpectedError != null) {
        SafeErrorFallbackScreen(
            errorMessage = unexpectedError ?: "Kesalahan tidak diketahui",
            onRecover = {
                unexpectedError = null
                viewModel.navigateTo(Screen.MainMenu, clearHistoryToMenu = true)
            }
        )
        return
    }

    val gameState by viewModel.gameState.collectAsStateWithLifecycle()
    val currentScreen by viewModel.screenState.collectAsStateWithLifecycle()
    val storageWarning by viewModel.storageWarning.collectAsStateWithLifecycle()

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.setAppForeground(true)
                Lifecycle.Event.ON_PAUSE -> viewModel.setAppForeground(false)
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    var showMaterialsSheet by remember { mutableStateOf(false) }
    var materialsInitialTopic by remember { mutableStateOf(0) }
    var showBoardSheet by remember { mutableStateOf(false) }
    var boardFocusLevel by remember { mutableStateOf<Int?>(null) }
    var showJournalSheet by remember { mutableStateOf(false) }
    var journalActiveLevel by remember { mutableStateOf(1) }

    val openMaterialsForLevel: (Int) -> Unit = { topicIdx ->
        materialsInitialTopic = topicIdx
        showMaterialsSheet = true
    }

    val audioControls = AudioControlsState(
        musicEnabled = gameState.musicEnabled,
        sfxEnabled = gameState.sfxEnabled,
        musicVolume = gameState.musicVolume,
        onToggleMusic = { viewModel.toggleMusic() },
        onToggleSfx = { viewModel.toggleSfx() },
        onChangeVolume = { viewModel.setMusicVolume(it) },
        onPlayClick = { viewModel.playClickSfx() },
        onPlayCorrect = { viewModel.playCorrectSfx() },
        onPlayWrong = { viewModel.playWrongSfx() }
    )

    CompositionLocalProvider(LocalAudioControls provides audioControls) {
        AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
        },
        label = "screen_transition"
    ) { screen ->
        when (screen) {
            is Screen.Splash -> {
                SplashScreen(
                    onEnterMenu = { viewModel.navigateTo(Screen.MainMenu) }
                )
            }

            is Screen.MainMenu -> {
                MainMenuScreen(
                    gameState = gameState,
                    storageWarning = storageWarning,
                    onNavigate = { target -> viewModel.navigateTo(target) },
                    onAcknowledgeNotice = { viewModel.acknowledgeStorageNotice() }
                )
            }

            is Screen.Profile -> {
                ProfileScreen(
                    gameState = gameState,
                    onBack = { viewModel.navigateBack() },
                    onSaveProfile = { code, alias, group ->
                        viewModel.updateProfile(code, alias, group)
                    },
                    onResetProgress = { viewModel.resetAllProgress() }
                )
            }

            is Screen.Guide -> {
                GuideScreen(
                    onBack = { viewModel.navigateBack() },
                    onOpenMaterials = { viewModel.navigateTo(Screen.Materials) }
                )
            }

            is Screen.About -> {
                AboutScreen(
                    onBack = { viewModel.navigateBack() }
                )
            }

            is Screen.Materials -> {
                MaterialsScreen(
                    onBack = { viewModel.navigateBack() }
                )
            }

            is Screen.Pretest -> {
                AssessmentScreen(
                    isPosttest = false,
                    gameState = gameState,
                    onSelectAnswer = { qId, optIdx ->
                        viewModel.selectAssessmentAnswer(isPosttest = false, questionId = qId, optionIndex = optIdx)
                    },
                    onSubmitTest = { viewModel.submitAssessment(isPosttest = false) },
                    onBack = { viewModel.navigateBack() },
                    onGoToResults = { viewModel.navigateTo(Screen.Results) }
                )
            }

            is Screen.Posttest -> {
                AssessmentScreen(
                    isPosttest = true,
                    gameState = gameState,
                    onSelectAnswer = { qId, optIdx ->
                        viewModel.selectAssessmentAnswer(isPosttest = true, questionId = qId, optionIndex = optIdx)
                    },
                    onSubmitTest = { viewModel.submitAssessment(isPosttest = true) },
                    onBack = { viewModel.navigateBack() },
                    onGoToResults = { viewModel.navigateTo(Screen.Results) }
                )
            }

            is Screen.WorldMap -> {
                WorldMapScreen(
                    gameState = gameState,
                    onSelectLevel = { levelId ->
                        viewModel.restoreFullLives()
                        viewModel.navigateTo(Screen.LevelCase(levelId))
                    },
                    onOpenMaterials = { openMaterialsForLevel(0) },
                    onOpenJournal = {
                        journalActiveLevel = 1
                        showJournalSheet = true
                    },
                    onOpenBoard = {
                        boardFocusLevel = null
                        showBoardSheet = true
                    },
                    onGoToPosttest = { viewModel.navigateTo(Screen.Posttest) },
                    onGoToResults = { viewModel.navigateTo(Screen.Results) },
                    onBack = { viewModel.navigateBack() }
                )
            }

            is Screen.LevelCase -> {
                LevelCaseScreen(
                    levelId = screen.levelId,
                    gameState = gameState,
                    onDiscoverHotspot = { lId, hsId -> viewModel.discoverHotspot(lId, hsId) },
                    onMarkWitnessTalked = { lId -> viewModel.markWitnessTalked(lId) },
                    onScratchpadChange = { lId, note -> viewModel.updateScratchpad(lId, note) },
                    onUseHint = { viewModel.useHint() },
                    onRecordStepResult = { lId, stepIdx, ok, usedHint, reasoning ->
                        viewModel.recordStepResult(lId, stepIdx, ok, usedHint, reasoning)
                    },
                    onRestartLevel = { lId -> viewModel.restartLevelAfterGameOver(lId) },
                    onOpenMaterials = { openMaterialsForLevel((screen.levelId - 1).coerceIn(0, 7)) },
                    onOpenJournal = {
                        journalActiveLevel = screen.levelId
                        showJournalSheet = true
                    },
                    onOpenBoard = {
                        boardFocusLevel = screen.levelId
                        showBoardSheet = true
                    },
                    onNextLevel = { nextId ->
                        viewModel.restoreFullLives()
                        viewModel.navigateTo(Screen.LevelCase(nextId))
                    },
                    onGoToPosttest = { viewModel.navigateTo(Screen.Posttest) },
                    onBackToMap = { viewModel.navigateBack() }
                )
            }

            is Screen.Results -> {
                ResultsDashboardScreen(
                    gameState = gameState,
                    onGenerateCsv = { viewModel.generateCsvContent() },
                    onOpenPretest = { viewModel.navigateTo(Screen.Pretest) },
                    onOpenPosttest = { viewModel.navigateTo(Screen.Posttest) },
                    onBack = { viewModel.navigateBack() }
                )
            }
        }
    }

    if (showMaterialsSheet) {
        MaterialsModalSheet(
            initialTopicIndex = materialsInitialTopic,
            onDismiss = { showMaterialsSheet = false }
        )
    }

    if (showBoardSheet) {
        InvestigationBoardSheet(
            gameState = gameState,
            focusLevelId = boardFocusLevel,
            onDismiss = { showBoardSheet = false }
        )
    }

        if (showJournalSheet) {
            DetectiveJournalSheet(
                gameState = gameState,
                activeLevelId = journalActiveLevel,
                onScratchpadChange = { lId, note -> viewModel.updateScratchpad(lId, note) },
                onDismiss = { showJournalSheet = false }
            )
        }
    }
}
