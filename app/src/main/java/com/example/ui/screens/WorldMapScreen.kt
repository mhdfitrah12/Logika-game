package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.LevelsRepository
import com.example.data.model.GameState
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.DetectiveTopBar
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.LocalAudioControls
import com.example.ui.components.LogicCrystalCanvas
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
fun WorldMapScreen(
    gameState: GameState,
    onSelectLevel: (Int) -> Unit,
    onOpenMaterials: () -> Unit,
    onOpenJournal: () -> Unit,
    onOpenBoard: () -> Unit,
    onGoToPosttest: () -> Unit,
    onGoToResults: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val completedCount = gameState.levelProgress.values.count { it.completed }
    val allCompleted = completedCount == 8

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Peta Wilayah Academy",
                subtitle = "Pilih Kasus Investigasi ($completedCount/8 Selesai)",
                onBack = onBack,
                onOpenBoard = onOpenBoard,
                onOpenJournal = onOpenJournal,
                onOpenMaterials = onOpenMaterials,
                showHudStats = true,
                score = gameState.totalGameScore,
                xp = gameState.totalXp,
                lives = gameState.lives,
                maxLives = gameState.maxLives
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Crystal Status Header
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            LogicCrystalCanvas(
                                modifier = Modifier.size(64.dp),
                                restoredRatio = (completedCount / 8f).coerceAtLeast(0.12f)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (allCompleted) "The Logic Crystal Pulih!"
                                    else "Jejak Misteri Logic Academy",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SoftGold
                                )
                                Text(
                                    text = if (allCompleted) "Seluruh 8 kasus tuntas. Lanjutkan ke Posttest & Dashboard Evaluasi!"
                                    else "Selesaikan Level 1–7 secara berurutan untuk membuka gerbang Level 8: Final Mystery.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ParchmentMuted
                                )
                            }
                        }
                    }

                    if (!gameState.pretestResult.completed) {
                        DarkAcademiaCard(
                            containerColor = BurgundySurface.copy(alpha = 0.45f),
                            borderColor = CrimsonSeal
                        ) {
                            Text(
                                text = "Saran Akademik: Anda belum menyelesaikan Pretest (20 soal). Disarankan mengerjakan Pretest dari Menu Utama sebelum menyelidiki terlalu jauh.",
                                style = MaterialTheme.typography.bodySmall,
                                color = IvoryWhite
                            )
                        }
                    }

                    // 8 Regions Trail
                    LevelsRepository.levels.forEachIndexed { idx, level ->
                        val lp = gameState.levelProgress[level.id]
                        val unlocked = lp?.unlocked == true
                        val completed = lp?.completed == true
                        val stars = lp?.stars ?: 0
                        val evidenceFound = lp?.discoveredEvidenceIds?.size ?: 0

                        val audio = LocalAudioControls.current
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .alpha(if (unlocked) 1f else 0.62f)
                                .clickable(enabled = unlocked) {
                                    audio.onPlayClick()
                                    onSelectLevel(level.id)
                                }
                                .testTag("world_map_level_${level.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = when {
                                    level.isFinalMystery && unlocked -> BurgundySurface.copy(alpha = 0.72f)
                                    completed -> EmeraldSurface.copy(alpha = 0.55f)
                                    unlocked -> MidnightBlue
                                    else -> CharcoalBlack.copy(alpha = 0.8f)
                                }
                            ),
                            border = BorderStroke(
                                width = if (level.isFinalMystery) 1.6.dp else 1.dp,
                                color = when {
                                    completed -> EmeraldLogic
                                    unlocked -> AntiqueGold
                                    else -> DeepSlate
                                }
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Node Emblem
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                completed -> EmeraldLogic
                                                unlocked -> Burgundy
                                                else -> DeepSlate
                                            }
                                        )
                                        .border(1.5.dp, if (unlocked) SoftGold else OutlineGoldMuted, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = when {
                                            completed -> Icons.Default.CheckCircle
                                            !unlocked -> Icons.Default.Lock
                                            level.isFinalMystery -> Icons.Default.AutoAwesome
                                            else -> Icons.Default.PlayArrow
                                        },
                                        contentDescription = level.title,
                                        tint = IvoryWhite
                                    )
                                }

                                Spacer(Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        CaseBadge(
                                            text = level.codeName,
                                            backgroundColor = if (level.isFinalMystery) Burgundy else DeepSlate,
                                            borderColor = if (level.isFinalMystery) SoftGold else OutlineGoldMuted
                                        )
                                        Text(
                                            text = if (completed) "Selesai" else if (unlocked) "Terbuka" else "Terkunci",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (completed) EmeraldLogic else if (unlocked) SoftGold else ParchmentMuted
                                        )
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = level.title,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = IvoryWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = level.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SoftGold
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Bukti: $evidenceFound/${level.evidenceList.size}  •  ${level.steps.size} Tahap",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = ParchmentMuted
                                        )
                                        if (completed) {
                                            Row {
                                                for (s in 1..3) {
                                                    Icon(
                                                        imageVector = Icons.Default.Star,
                                                        contentDescription = null,
                                                        tint = if (s <= stars) AntiqueGold else DeepSlate,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (idx < LevelsRepository.levels.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(14.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.size(width = 4.dp, height = 14.dp)) {
                                    drawLine(
                                        color = OutlineGoldMuted,
                                        start = Offset(size.width / 2f, 0f),
                                        end = Offset(size.width / 2f, size.height),
                                        strokeWidth = 2.dp.toPx(),
                                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.8f)) {
                        Text("Langkah Setelah Investigasi", style = MaterialTheme.typography.titleMedium, color = SoftGold)
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            GoldPrimaryButton(
                                text = "Posttest (20 Soal)",
                                onClick = onGoToPosttest,
                                modifier = Modifier.weight(1f),
                                testTag = "world_map_posttest_btn"
                            )
                            BurgundyOutlinedButton(
                                text = "Hasil & CSV",
                                onClick = onGoToResults,
                                modifier = Modifier.weight(1f),
                                testTag = "world_map_results_btn"
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}
