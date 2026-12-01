package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.LevelsRepository
import com.example.data.model.ChallengeStep
import com.example.data.model.EvidenceItem
import com.example.data.model.GameState
import com.example.data.model.LevelProgress
import com.example.data.model.RoomHotspot
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.CharacterPortraitCanvas
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.DetectiveTopBar
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.InteractiveRoomScene
import com.example.ui.components.LocalAudioControls
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.Burgundy
import com.example.ui.theme.BurgundySurface
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonSeal
import com.example.ui.theme.DeepSlate
import com.example.ui.theme.EmeraldLogic
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MidnightBlue
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.ParchmentMuted
import com.example.ui.theme.SoftGold

@Composable
fun LevelCaseScreen(
    levelId: Int,
    gameState: GameState,
    onDiscoverHotspot: (Int, String) -> Unit,
    onMarkWitnessTalked: (Int) -> Unit,
    onScratchpadChange: (Int, String) -> Unit,
    onUseHint: () -> Unit,
    onRecordStepResult: (levelId: Int, stepIndex: Int, isCorrect: Boolean, usedHintInLevel: Boolean, reasoningText: String?) -> Unit,
    onRestartLevel: (Int) -> Unit,
    onOpenMaterials: () -> Unit,
    onOpenJournal: () -> Unit,
    onOpenBoard: () -> Unit,
    onNextLevel: (Int) -> Unit,
    onGoToPosttest: () -> Unit,
    onBackToMap: () -> Unit
) {
    BackHandler { onBackToMap() }

    val level = remember(levelId) {
        LevelsRepository.levels.find { it.id == levelId } ?: LevelsRepository.levels.first()
    }
    val progress = gameState.levelProgress[level.id] ?: LevelProgress(level.id, unlocked = true)

    var selectedTab by remember(levelId) { mutableIntStateOf(0) } // 0: TKP & Saksi, 1: Bukti & Jurnal, 2: Tantangan
    var activeStepIdx by remember(levelId) {
        val nextIncomplete = level.steps.indices.firstOrNull { !progress.completedStepIndices.contains(it) } ?: 0
        mutableIntStateOf(nextIncomplete)
    }
    var usedHintInLevel by remember(levelId) { mutableStateOf(false) }
    var visibleHintStepId by remember(levelId) { mutableStateOf<String?>(null) }
    var latestDiscovery by remember(levelId) { mutableStateOf<Pair<RoomHotspot, EvidenceItem?>?>(null) }
    var feedbackBanner by remember(levelId) { mutableStateOf<Pair<Boolean, String>?>(null) }
    var showCompletionModal by remember(levelId) { mutableStateOf(false) }

    val isGameOver = gameState.lives <= 0

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "${level.codeName}: ${level.title}",
                subtitle = level.subtitle,
                onBack = onBackToMap,
                onOpenBoard = onOpenBoard,
                onOpenJournal = onOpenJournal,
                onOpenMaterials = onOpenMaterials,
                showHudStats = true,
                score = gameState.totalGameScore,
                xp = gameState.totalXp,
                lives = gameState.lives,
                maxLives = gameState.maxLives
            )

            val audio = LocalAudioControls.current
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = CharcoalBlack,
                contentColor = SoftGold,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = AntiqueGold
                    )
                }
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { audio.onPlayClick(); selectedTab = 0 },
                    text = { Text("1. Ruang TKP", style = MaterialTheme.typography.labelLarge) },
                    modifier = Modifier.testTag("level_tab_tkp")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { audio.onPlayClick(); selectedTab = 1 },
                    text = { Text("2. Bukti (${progress.discoveredEvidenceIds.size}/${level.evidenceList.size})", style = MaterialTheme.typography.labelLarge) },
                    modifier = Modifier.testTag("level_tab_evidence")
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { audio.onPlayClick(); selectedTab = 2 },
                    text = { Text("3. Puzzle (${progress.completedStepIndices.size}/${level.steps.size})", style = MaterialTheme.typography.labelLarge) },
                    modifier = Modifier.testTag("level_tab_puzzle")
                )
            }

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 800.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    when (selectedTab) {
                        // TAB 0: RUANG TKP & DIALOG SAKSI
                        0 -> {
                            DarkAcademiaCard(borderColor = AntiqueGold) {
                                CaseBadge(text = "PENGANTAR KASUS • ${level.topicTag}")
                                Spacer(Modifier.height(6.dp))
                                Text(text = level.storyIntro, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = "Tujuan Misi: ${level.missionGoal}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SoftGold
                                )
                            }

                            // Interactive SVG-like Canvas Room with Hotspots
                            InteractiveRoomScene(
                                levelId = level.id,
                                hotspots = level.hotspots,
                                discoveredHotspotIds = progress.discoveredHotspots,
                                onHotspotClick = { hotspot ->
                                    onDiscoverHotspot(level.id, hotspot.id)
                                    val ev = hotspot.evidenceId?.let { id -> level.evidenceList.find { it.id == id } }
                                    latestDiscovery = hotspot to ev
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(230.dp)
                            )

                            // Evidence Discovery Reveal Banner
                            AnimatedVisibility(visible = latestDiscovery != null) {
                                latestDiscovery?.let { (hs, ev) ->
                                    DarkAcademiaCard(
                                        containerColor = EmeraldSurface.copy(alpha = 0.85f),
                                        borderColor = EmeraldLogic
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = SoftGold)
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                text = "Petunjuk Ditemukan: ${hs.title}",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = SoftGold
                                            )
                                        }
                                        Spacer(Modifier.height(6.dp))
                                        Text(text = hs.discoveryText, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                                        if (ev != null) {
                                            Spacer(Modifier.height(6.dp))
                                            Text(
                                                text = "+ Kartu Bukti Ditambahkan: [${ev.title}] — ${ev.logicClue}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = EmeraldLogic
                                            )
                                        }
                                    }
                                }
                            }

                            // Character Witness / Mentor Dialog
                            DarkAcademiaCard(borderColor = OutlineGoldMuted) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CharacterPortraitCanvas(
                                        portraitId = level.mentorDialog.portraitId,
                                        modifier = Modifier.size(62.dp)
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = AntiqueGold, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = level.mentorDialog.characterName,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = SoftGold
                                            )
                                        }
                                        Text(
                                            text = level.mentorDialog.role,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ParchmentMuted
                                        )
                                    }
                                    if (progress.talkedToWitness) {
                                        CaseBadge(text = "Tercatat", backgroundColor = EmeraldSurface, borderColor = EmeraldLogic)
                                    }
                                }
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = "\"${level.mentorDialog.quote}\"",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = IvoryWhite
                                )
                                Spacer(Modifier.height(8.dp))
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(CharcoalBlack.copy(alpha = 0.65f))
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = "Inti Kesaksian: ${level.mentorDialog.clueSummary}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SoftGold
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = level.mentorDialog.formulaTip,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ParchmentMuted
                                    )
                                }
                                if (!progress.talkedToWitness) {
                                    Spacer(Modifier.height(10.dp))
                                    BurgundyOutlinedButton(
                                        text = "Catat Kesaksian ke Detective Journal (+10 Skor)",
                                        onClick = { onMarkWitnessTalked(level.id) },
                                        modifier = Modifier.fillMaxWidth(),
                                        testTag = "record_witness_button"
                                    )
                                }
                            }

                            GoldPrimaryButton(
                                text = "Lanjut ke Tantangan Logika",
                                onClick = { selectedTab = 2 },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "go_to_puzzle_tab"
                            )
                        }

                        // TAB 1: KARTU BUKTI & CATATAN SCRATCHPAD
                        1 -> {
                            DarkAcademiaCard(borderColor = AntiqueGold) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.FolderSpecial, contentDescription = null, tint = AntiqueGold)
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        text = "Kartu Bukti Kasus (${progress.discoveredEvidenceIds.size}/${level.evidenceList.size})",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = SoftGold
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                level.evidenceList.forEach { ev ->
                                    val found = progress.discoveredEvidenceIds.contains(ev.id)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (found) DeepSlate else CharcoalBlack)
                                            .border(1.dp, if (found) AntiqueGold else DeepSlate, RoundedCornerShape(10.dp))
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            imageVector = if (found) Icons.Default.PushPin else Icons.Default.Search,
                                            contentDescription = null,
                                            tint = if (found) CrimsonSeal else ParchmentMuted.copy(alpha = 0.5f),
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = if (found) ev.title else "Bukti Tersembunyi",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = if (found) IvoryWhite else ParchmentMuted
                                                )
                                                if (found) {
                                                    Text(ev.symbolTag, style = MaterialTheme.typography.labelSmall, color = SoftGold)
                                                }
                                            }
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                text = if (found) "${ev.summary}\nAturan Bantu: ${ev.logicClue}"
                                                else "Kembali ke tab Ruang TKP dan ketuk semua titik emas untuk menemukan bukti ini.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = ParchmentMuted
                                            )
                                        }
                                    }
                                }
                            }

                            DarkAcademiaCard {
                                Text(
                                    text = "Catatan Investigasi Pribadi (Tersimpan Otomatis)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SoftGold
                                )
                                Spacer(Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = progress.scratchpadNote,
                                    onValueChange = { onScratchpadChange(level.id, it) },
                                    modifier = Modifier.fillMaxWidth().height(130.dp),
                                    placeholder = { Text("Tulis coretan simbol p, q, r atau tabel Anda di sini...") },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = AntiqueGold,
                                        unfocusedBorderColor = OutlineGoldMuted,
                                        focusedTextColor = IvoryWhite,
                                        unfocusedTextColor = IvoryWhite,
                                        cursorColor = AntiqueGold
                                    )
                                )
                            }
                        }

                        // TAB 2: TANTANGAN LOGIKA MULTI-LANGKAH
                        2 -> {
                            val step = level.steps[activeStepIdx.coerceIn(0, level.steps.lastIndex)]
                            val isStepDone = progress.completedStepIndices.contains(activeStepIdx)

                            // Progress step indicator
                            DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.78f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Progres Tantangan: ${progress.completedStepIndices.size} / ${level.steps.size} Tahap",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = SoftGold
                                    )
                                    CaseBadge(text = step.indicator.code + " • " + step.indicator.shortLabel)
                                }
                                Spacer(Modifier.height(8.dp))
                                LinearProgressIndicator(
                                    progress = { progress.completedStepIndices.size.toFloat() / level.steps.size.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = AntiqueGold,
                                    trackColor = DeepSlate
                                )
                                Spacer(Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    level.steps.forEachIndexed { idx, _ ->
                                        val done = progress.completedStepIndices.contains(idx)
                                        val current = idx == activeStepIdx
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(34.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(
                                                    when {
                                                        current -> AntiqueGold
                                                        done -> EmeraldSurface
                                                        else -> DeepSlate
                                                    }
                                                )
                                                .border(
                                                    1.dp,
                                                    if (current) SoftGold else if (done) EmeraldLogic else OutlineGoldMuted,
                                                    RoundedCornerShape(8.dp)
                                                )
                                                .clickable {
                                                    activeStepIdx = idx
                                                    feedbackBanner = null
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = if (done) "✓ ${idx + 1}" else "Tahap ${idx + 1}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (current) CharcoalBlack else IvoryWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }

                            // Active Puzzle Step Card
                            ChallengeStepRenderer(
                                step = step,
                                isAlreadySolved = isStepDone,
                                savedReasoning = if (step is ChallengeStep.OpenReasoning) progress.finalReasoningText else "",
                                onSubmitResult = { ok, reasoning ->
                                    onRecordStepResult(level.id, activeStepIdx, ok, usedHintInLevel, reasoning)
                                    if (ok) {
                                        feedbackBanner = true to step.explanation
                                        val newlyAllDone = (progress.completedStepIndices + activeStepIdx).size >= level.steps.size
                                        if (newlyAllDone) {
                                            showCompletionModal = true
                                        }
                                    } else {
                                        feedbackBanner = false to "Jawaban belum tepat! Nyawa berkurang 1. Periksa kembali bukti TKP, gunakan Hint bila perlu, atau buka menu Materi."
                                    }
                                }
                            )

                            // Hint & Quick Help Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                BurgundyOutlinedButton(
                                    text = "Gunakan Hint (-15 Skor)",
                                    onClick = {
                                        if (visibleHintStepId != step.id) {
                                            onUseHint()
                                            usedHintInLevel = true
                                            visibleHintStepId = step.id
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    testTag = "use_hint_button"
                                )
                                BurgundyOutlinedButton(
                                    text = "Buka Materi",
                                    onClick = onOpenMaterials,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            AnimatedVisibility(visible = visibleHintStepId == step.id) {
                                DarkAcademiaCard(
                                    containerColor = DeepSlate,
                                    borderColor = AntiqueGold
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = SoftGold)
                                        Spacer(Modifier.width(8.dp))
                                        Text("Petunjuk Detektif (Hint)", style = MaterialTheme.typography.titleMedium, color = SoftGold)
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Text(text = step.hint, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                                }
                            }

                            AnimatedVisibility(visible = feedbackBanner != null) {
                                feedbackBanner?.let { (isOk, msg) ->
                                    DarkAcademiaCard(
                                        containerColor = if (isOk) EmeraldSurface else BurgundySurface,
                                        borderColor = if (isOk) EmeraldLogic else CrimsonSeal
                                    ) {
                                        Text(
                                            text = if (isOk) "Analisis Tepat! (+50 Skor, +25 XP)" else "Analisis Perlu Koreksi (-1 Nyawa)",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (isOk) EmeraldLogic else SoftGold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(text = msg, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                                        if (isOk && activeStepIdx < level.steps.lastIndex) {
                                            Spacer(Modifier.height(10.dp))
                                            GoldPrimaryButton(
                                                text = "Lanjut ke Tahap ${activeStepIdx + 2}",
                                                onClick = {
                                                    activeStepIdx++
                                                    feedbackBanner = null
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                                testTag = "next_puzzle_step_button"
                                            )
                                        } else if (isOk && activeStepIdx == level.steps.lastIndex) {
                                            Spacer(Modifier.height(10.dp))
                                            GoldPrimaryButton(
                                                text = "Lihat Ringkasan Misi Selesai",
                                                onClick = { showCompletionModal = true },
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(18.dp))
                }
            }
        }
    }

    // Mission Completed Modal
    if (showCompletionModal) {
        val lpNow = gameState.levelProgress[level.id]
        AlertDialog(
            onDismissRequest = { showCompletionModal = false },
            containerColor = MidnightBlue,
            titleContentColor = SoftGold,
            textContentColor = IvoryWhite,
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    CaseBadge(text = "MISI SELESAI")
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = if (level.isFinalMystery) "The Logic Crystal Pulih!" else level.title,
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        val stars = lpNow?.stars ?: 3
                        for (i in 1..3) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = if (i <= stars) AntiqueGold else DeepSlate,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                    Text(
                        text = "Penghargaan: ${level.rewardTitle}\nBonus XP: +${level.rewardXp} XP\nTotal Skor Game: ${gameState.totalGameScore}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = IvoryWhite,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (level.isFinalMystery) {
                        Text(
                            text = "Seluruh 8 kasus di Logic Academy telah tuntas! Langkah selanjutnya adalah mengerjakan Posttest (20 soal) untuk mengukur peningkatan kemampuan berpikir logis Anda.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftGold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            },
            confirmButton = {
                if (level.id < 8) {
                    Button(
                        onClick = {
                            showCompletionModal = false
                            onNextLevel(level.id + 1)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = CharcoalBlack)
                    ) { Text("Lanjut Level ${level.id + 1}") }
                } else {
                    Button(
                        onClick = {
                            showCompletionModal = false
                            onGoToPosttest()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = CharcoalBlack)
                    ) { Text("Buka Posttest") }
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showCompletionModal = false
                    onBackToMap()
                }) { Text("Peta Dunia", color = SoftGold) }
            }
        )
    }

    // Game Over Modal (Restart Level)
    if (isGameOver) {
        AlertDialog(
            onDismissRequest = {},
            containerColor = BurgundySurface,
            titleContentColor = SoftGold,
            textContentColor = IvoryWhite,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = SoftGold)
                    Spacer(Modifier.width(8.dp))
                    Text("Nyawa Habis (Game Over)")
                }
            },
            text = {
                Text("Nyawa investigasi Anda habis pada kasus ini. Jangan khawatir—tinjau kembali bukti TKP atau Materi Logika, lalu ulangi level dengan nyawa penuh!")
            },
            confirmButton = {
                Button(
                    onClick = {
                        feedbackBanner = null
                        activeStepIdx = 0
                        onRestartLevel(level.id)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = CharcoalBlack),
                    modifier = Modifier.testTag("restart_level_button")
                ) { Text("Ulangi Level") }
            },
            dismissButton = {
                TextButton(onClick = {
                    onRestartLevel(level.id)
                    onBackToMap()
                }) { Text("Kembali ke Peta", color = IvoryWhite) }
            }
        )
    }
}

@Composable
private fun ChallengeStepRenderer(
    step: ChallengeStep,
    isAlreadySolved: Boolean,
    savedReasoning: String,
    onSubmitResult: (Boolean, String?) -> Unit
) {
    DarkAcademiaCard(borderColor = AntiqueGold) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CaseBadge(text = step.gameplayModeLabel)
            if (isAlreadySolved) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldLogic, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Tuntas", style = MaterialTheme.typography.labelSmall, color = EmeraldLogic)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(text = step.title, style = MaterialTheme.typography.titleLarge, color = SoftGold)
        Spacer(Modifier.height(4.dp))
        Text(text = step.instruction, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
        Spacer(Modifier.height(12.dp))

        val audio = LocalAudioControls.current
        when (step) {
            is ChallengeStep.MultipleChoice -> {
                var selectedOpt by remember(step.id) { mutableIntStateOf(if (isAlreadySolved) step.correctIndex else -1) }
                Text(
                    text = step.scenarioBox,
                    style = MaterialTheme.typography.labelMedium,
                    color = SoftGold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(CharcoalBlack.copy(alpha = 0.78f))
                        .border(1.dp, OutlineGoldMuted, RoundedCornerShape(10.dp))
                        .padding(12.dp)
                )
                Spacer(Modifier.height(10.dp))
                step.options.forEachIndexed { idx, opt ->
                    val selected = selectedOpt == idx
                    Surface(
                        color = if (selected) DeepSlate else CharcoalBlack.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) AntiqueGold else OutlineGoldMuted),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                audio.onPlayClick()
                                selectedOpt = idx
                            }
                            .testTag("puzzle_mc_opt_$idx")
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${'A' + idx}.",
                                style = MaterialTheme.typography.labelLarge,
                                color = SoftGold,
                                modifier = Modifier.width(26.dp)
                            )
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyMedium,
                                color = IvoryWhite,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Verifikasi Jawaban",
                    onClick = { onSubmitResult(selectedOpt == step.correctIndex, null) },
                    enabled = selectedOpt >= 0,
                    playClickSound = false,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "puzzle_submit_button"
                )
            }

            is ChallengeStep.CategoryMatching -> {
                val assignments = remember(step.id) {
                    mutableStateMapOf<Int, Int>().apply {
                        if (isAlreadySolved) {
                            step.correctCategoryIndexPerItem.forEachIndexed { i, cat -> put(i, cat) }
                        }
                    }
                }
                var activeItemIdx by remember(step.id) { mutableIntStateOf(0) }

                Text(
                    text = "1) Pilih kartu pernyataan, lalu 2) ketuk kategori tujuannya (mendukung tap-to-select di layar sentuh & tetikus):",
                    style = MaterialTheme.typography.bodySmall,
                    color = ParchmentMuted
                )
                Spacer(Modifier.height(8.dp))

                step.items.forEachIndexed { idx, itemText ->
                    val assignedCat = assignments[idx]
                    val isFocused = activeItemIdx == idx
                    Surface(
                        color = if (isFocused) DeepSlate else CharcoalBlack.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(if (isFocused) 2.dp else 1.dp, if (isFocused) AntiqueGold else OutlineGoldMuted),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                audio.onPlayClick()
                                activeItemIdx = idx
                            }
                            .testTag("match_item_$idx")
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = itemText, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = if (assignedCat != null) "Kategori terpilih: ${step.categories[assignedCat]}"
                                else "Belum dikelompokkan (ketuk kategori di bawah)",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (assignedCat != null) EmeraldLogic else SoftGold
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Pasangkan Item #${activeItemIdx + 1} ke Kategori:",
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftGold
                )
                Spacer(Modifier.height(6.dp))

                step.categories.chunked(2).forEachIndexed { rowIdx, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pair.forEachIndexed { colIdx, catName ->
                            val catIdx = rowIdx * 2 + colIdx
                            BurgundyOutlinedButton(
                                text = catName,
                                onClick = {
                                    assignments[activeItemIdx] = catIdx
                                    val nextUnassigned = step.items.indices.firstOrNull { assignments[it] == null }
                                    if (nextUnassigned != null) activeItemIdx = nextUnassigned
                                },
                                modifier = Modifier.weight(1f),
                                testTag = "match_cat_$catIdx"
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Periksa Klasifikasi (${assignments.size}/${step.items.size})",
                    onClick = {
                        val allMatch = step.items.indices.all { idx ->
                            assignments[idx] == step.correctCategoryIndexPerItem[idx]
                        }
                        onSubmitResult(allMatch, null)
                    },
                    enabled = assignments.size == step.items.size,
                    playClickSound = false,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "puzzle_submit_button"
                )
            }

            is ChallengeStep.TruthTablePuzzle -> {
                val editableCount = step.headers.size - step.fixedColumnsCount
                val cellValues = remember(step.id) {
                    mutableStateListOf<MutableList<String>>().apply {
                        step.rows.indices.forEach { r ->
                            val rowVals = if (isAlreadySolved) {
                                step.expectedEditableValues[r].toMutableList()
                            } else {
                                MutableList(editableCount) { "B" }
                            }
                            add(rowVals)
                        }
                    }
                }

                Text(
                    text = "Ketuk sel berbingkai emas untuk mengganti nilai B (Benar) ↔ S (Salah):",
                    style = MaterialTheme.typography.bodySmall,
                    color = ParchmentMuted
                )
                Spacer(Modifier.height(8.dp))

                // Table Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                        .background(Burgundy)
                        .padding(vertical = 8.dp, horizontal = 6.dp)
                ) {
                    step.headers.forEach { h ->
                        Text(
                            text = h,
                            style = MaterialTheme.typography.labelSmall,
                            color = SoftGold,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Table Rows
                step.rows.forEachIndexed { rIdx, fixedCols ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (rIdx % 2 == 0) CharcoalBlack.copy(alpha = 0.7f) else MidnightBlue.copy(alpha = 0.7f))
                            .border(0.5.dp, OutlineGoldMuted.copy(alpha = 0.5f))
                            .padding(vertical = 6.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        fixedCols.forEach { valStr ->
                            Text(
                                text = valStr,
                                style = MaterialTheme.typography.labelMedium,
                                color = IvoryWhite,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        for (cOffset in 0 until editableCount) {
                            val currentVal = cellValues[rIdx][cOffset]
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = 3.dp)
                                    .height(40.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (currentVal == "B") EmeraldSurface else BurgundySurface)
                                    .border(1.5.dp, AntiqueGold, RoundedCornerShape(8.dp))
                                    .clickable {
                                        audio.onPlayClick()
                                        cellValues[rIdx][cOffset] = if (currentVal == "B") "S" else "B"
                                    }
                                    .testTag("tt_cell_${rIdx}_$cOffset"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = currentVal,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (currentVal == "B") EmeraldLogic else SoftGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Validasi Tabel Kebenaran",
                    onClick = {
                        val allCorrect = step.expectedEditableValues.indices.all { r ->
                            step.expectedEditableValues[r].indices.all { c ->
                                cellValues[r][c] == step.expectedEditableValues[r][c]
                            }
                        }
                        onSubmitResult(allCorrect, null)
                    },
                    playClickSound = false,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "puzzle_submit_button"
                )
            }

            is ChallengeStep.ChainOrdering -> {
                val chosenForSlot = remember(step.id) {
                    mutableStateMapOf<Int, Int>().apply {
                        if (isAlreadySolved) {
                            step.expectedOrderIndices.forEachIndexed { slot, cardIdx -> put(slot, cardIdx) }
                        }
                    }
                }
                var activeSlot by remember(step.id) { mutableIntStateOf(0) }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(CharcoalBlack.copy(alpha = 0.72f))
                        .border(1.dp, OutlineGoldMuted, RoundedCornerShape(10.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Premis Kasus:", style = MaterialTheme.typography.labelLarge, color = SoftGold)
                    step.contextPremises.forEach { p ->
                        Text(text = "• $p", style = MaterialTheme.typography.bodySmall, color = IvoryWhite)
                    }
                }
                Spacer(Modifier.height(10.dp))

                step.stepSlots.forEachIndexed { slotIdx, slotLabel ->
                    val cardIdx = chosenForSlot[slotIdx]
                    val isSelectedSlot = activeSlot == slotIdx
                    Surface(
                        color = if (isSelectedSlot) DeepSlate else CharcoalBlack.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(if (isSelectedSlot) 2.dp else 1.dp, if (isSelectedSlot) AntiqueGold else OutlineGoldMuted),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { activeSlot = slotIdx }
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(text = slotLabel, style = MaterialTheme.typography.labelMedium, color = SoftGold)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = if (cardIdx != null) step.candidateCards[cardIdx] else "Ketuk kartu deduksi di bawah untuk mengisi slot ini",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (cardIdx != null) IvoryWhite else ParchmentMuted
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text("Pilih Kartu untuk Slot #${activeSlot + 1}:", style = MaterialTheme.typography.labelLarge, color = SoftGold)
                Spacer(Modifier.height(6.dp))
                step.candidateCards.forEachIndexed { cIdx, cardText ->
                    Surface(
                        color = DeepSlate.copy(alpha = 0.75f),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, OutlineGoldMuted),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clickable {
                                audio.onPlayClick()
                                chosenForSlot[activeSlot] = cIdx
                                val nextEmpty = step.stepSlots.indices.firstOrNull { chosenForSlot[it] == null }
                                if (nextEmpty != null) activeSlot = nextEmpty
                            }
                            .testTag("chain_card_$cIdx")
                    ) {
                        Text(
                            text = cardText,
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryWhite,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Uji Rantai Inferensi (${chosenForSlot.size}/${step.stepSlots.size})",
                    onClick = {
                        val valid = step.expectedOrderIndices.indices.all { slot ->
                            chosenForSlot[slot] == step.expectedOrderIndices[slot]
                        }
                        onSubmitResult(valid, null)
                    },
                    enabled = chosenForSlot.size == step.stepSlots.size,
                    playClickSound = false,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "puzzle_submit_button"
                )
            }

            is ChallengeStep.OpenReasoning -> {
                var reasoningInput by remember(step.id, savedReasoning) { mutableStateOf(savedReasoning) }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(CharcoalBlack.copy(alpha = 0.75f))
                        .border(1.dp, AntiqueGold.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = step.caseSummary, style = MaterialTheme.typography.bodySmall, color = IvoryWhite)
                    Text("Panduan Penalaran yang Harus Dijelaskan:", style = MaterialTheme.typography.labelLarge, color = SoftGold)
                    step.guidingQuestions.forEach { q ->
                        Text(text = q, style = MaterialTheme.typography.bodySmall, color = ParchmentMuted)
                    }
                }

                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = reasoningInput,
                    onValueChange = { reasoningInput = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .testTag("final_reasoning_input"),
                    label = { Text("Penjelasan Alasan & Proses Penalaran Anda") },
                    placeholder = {
                        Text("Jelaskan penerapan Hukum De Morgan, nilai kebenaran saksi Citra, serta Modus Tollens hingga menyimpulkan pelaku...")
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AntiqueGold,
                        unfocusedBorderColor = OutlineGoldMuted,
                        focusedLabelColor = SoftGold,
                        unfocusedLabelColor = ParchmentMuted,
                        focusedTextColor = IvoryWhite,
                        unfocusedTextColor = IvoryWhite,
                        cursorColor = AntiqueGold
                    )
                )

                Spacer(Modifier.height(6.dp))
                val trimmed = reasoningInput.trim()
                val lower = trimmed.lowercase()
                val matchedKeywords = step.requiredKeywords.count { lower.contains(it) }
                Text(
                    text = "Panjang argumen: ${trimmed.length} karakter (min. ${step.minCharacters}) • Konsep logika terdeteksi: $matchedKeywords/${step.requiredKeywords.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ParchmentMuted
                )

                Spacer(Modifier.height(12.dp))
                GoldPrimaryButton(
                    text = "Kirim Penalaran & Pulihkan The Logic Crystal",
                    onClick = {
                        val hasLength = trimmed.length >= step.minCharacters
                        val hasReasoningTerms = matchedKeywords >= 2
                        onSubmitResult(hasLength && hasReasoningTerms, trimmed)
                    },
                    enabled = trimmed.isNotEmpty(),
                    playClickSound = false,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "puzzle_submit_button"
                )
            }
        }
    }
}
