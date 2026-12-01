package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AssessmentRepository
import com.example.data.model.AssessmentQuestion
import com.example.data.model.GameState
import com.example.data.model.LogicalIndicator
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.DetectiveTopBar
import com.example.ui.components.GoldPrimaryButton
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
fun AssessmentScreen(
    isPosttest: Boolean,
    gameState: GameState,
    onSelectAnswer: (Int, Int) -> Unit,
    onSubmitTest: () -> Unit,
    onBack: () -> Unit,
    onGoToResults: () -> Unit
) {
    BackHandler { onBack() }

    val questions: List<AssessmentQuestion> = remember(isPosttest) {
        if (isPosttest) AssessmentRepository.posttestQuestions else AssessmentRepository.pretestQuestions
    }
    val result = if (isPosttest) gameState.posttestResult else gameState.pretestResult
    val activeAnswers = if (result.completed) result.selectedAnswers
    else if (isPosttest) gameState.posttestDraftAnswers
    else gameState.pretestDraftAnswers
    val elapsedSeconds = if (result.completed) result.durationSeconds
    else if (isPosttest) gameState.posttestElapsedSeconds
    else gameState.pretestElapsedSeconds

    var currentIndex by remember { mutableIntStateOf(0) }
    var showConfirmSubmit by remember { mutableStateOf(false) }

    val titleLabel = if (isPosttest) "Posttest Logika (20 Soal)" else "Pretest Logika (20 Soal)"
    val answeredCount = questions.count { activeAnswers[it.id] != null }

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = titleLabel,
                subtitle = if (result.completed) "Selesai • Nilai: ${result.scorePercent}/100"
                else "Terjawab $answeredCount/${questions.size} • Tanpa Hint",
                onBack = onBack
            )

            // Timer & strict mode notice
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CharcoalBlack.copy(alpha = 0.8f))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Timer, contentDescription = null, tint = SoftGold, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = formatDuration(elapsedSeconds),
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftGold
                    )
                }
                Text(
                    text = if (result.completed) "Mode Pembahasan Terbuka" else "Mode Ujian Ketat (Pembahasan Terkunci)",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (result.completed) EmeraldLogic else ParchmentMuted
                )
            }

            if (result.completed) {
                // Completed Assessment Summary + Full Kunci Jawaban & Pembahasan
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 760.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DarkAcademiaCard(borderColor = AntiqueGold) {
                            CaseBadge(text = if (isPosttest) "HASIL POSTTEST" else "HASIL PRETEST")
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Nilai Akademik: ${result.scorePercent} / 100",
                                style = MaterialTheme.typography.displayMedium,
                                color = SoftGold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Benar: ${result.correctCount} soal  •  Salah: ${result.wrongCount} soal  •  Waktu: ${formatDuration(result.durationSeconds)}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = IvoryWhite
                            )
                            Spacer(Modifier.height(10.dp))
                            Text("Capaian per Indikator Berpikir Logis:", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                            Spacer(Modifier.height(6.dp))
                            LogicalIndicator.entries.forEach { ind ->
                                val indQs = questions.filter { it.indicator == ind }
                                val indRight = indQs.count { result.selectedAnswers[it.id] == it.correctIndex }
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("${ind.code} • ${ind.shortLabel}", style = MaterialTheme.typography.bodySmall, color = ParchmentMuted)
                                    Text("$indRight / ${indQs.size} benar", style = MaterialTheme.typography.labelMedium, color = SoftGold)
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            GoldPrimaryButton(
                                text = "Buka Dashboard Hasil & Unduh CSV",
                                onClick = onGoToResults,
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "assessment_go_results"
                            )
                        }

                        Text(
                            text = "Kunci Jawaban & Pembahasan Lengkap",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftGold
                        )

                        questions.forEachIndexed { idx, q ->
                            val userChoice = result.selectedAnswers[q.id]
                            val isCorrect = userChoice == q.correctIndex
                            DarkAcademiaCard(
                                containerColor = CharcoalBlack.copy(alpha = 0.72f),
                                borderColor = if (isCorrect) EmeraldLogic else CrimsonSeal
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CaseBadge(text = "Soal ${idx + 1} • ${q.indicator.code} (${q.topicTag})")
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Cancel,
                                        contentDescription = null,
                                        tint = if (isCorrect) EmeraldLogic else CrimsonSeal
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(text = q.questionText, style = MaterialTheme.typography.bodyMedium, color = IvoryWhite)
                                if (!q.contextBlock.isNullOrBlank()) {
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = q.contextBlock,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SoftGold,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(DeepSlate)
                                            .padding(10.dp)
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                val userChoiceText = if (userChoice != null && userChoice in q.options.indices) {
                                    "${'A' + userChoice}. ${q.options[userChoice]}"
                                } else {
                                    "Tidak dijawab"
                                }
                                Text(
                                    text = "Jawaban Anda: $userChoiceText",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isCorrect) EmeraldLogic else CrimsonSeal
                                )
                                Text(
                                    text = "Kunci Jawaban: ${'A' + q.correctIndex}. ${q.options[q.correctIndex]}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SoftGold,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "Pembahasan: ${q.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ParchmentMuted
                                )
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                    }
                }
            } else {
                // Active Test Mode (NO hint, NO explanation)
                val audio = LocalAudioControls.current
                val q = questions[currentIndex]
                val chosen = activeAnswers[q.id]

                // Number navigator strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    questions.forEachIndexed { idx, item ->
                        val isAnswered = activeAnswers[item.id] != null
                        val isCurrent = idx == currentIndex
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCurrent -> AntiqueGold
                                        isAnswered -> EmeraldSurface
                                        else -> DeepSlate
                                    }
                                )
                                .border(
                                    width = 1.5.dp,
                                    color = when {
                                        isCurrent -> SoftGold
                                        isAnswered -> EmeraldLogic
                                        else -> OutlineGoldMuted
                                    },
                                    shape = CircleShape
                                )
                                .clickable {
                                    audio.onPlayClick()
                                    currentIndex = idx
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isCurrent) CharcoalBlack else IvoryWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 740.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DarkAcademiaCard(borderColor = AntiqueGold) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                CaseBadge(text = "SOAL ${currentIndex + 1} / ${questions.size}")
                                CaseBadge(
                                    text = "${q.indicator.code} • ${q.topicTag}",
                                    backgroundColor = DeepSlate,
                                    borderColor = OutlineGoldMuted
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = q.questionText,
                                style = MaterialTheme.typography.titleLarge,
                                color = IvoryWhite
                            )
                            if (!q.contextBlock.isNullOrBlank()) {
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = q.contextBlock,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SoftGold,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(CharcoalBlack.copy(alpha = 0.75f))
                                        .border(1.dp, OutlineGoldMuted, RoundedCornerShape(10.dp))
                                        .padding(12.dp)
                                )
                            }
                            Spacer(Modifier.height(14.dp))

                            q.options.forEachIndexed { optIdx, optText ->
                                val isSelected = chosen == optIdx
                                Surface(
                                    color = if (isSelected) DeepSlate else CharcoalBlack.copy(alpha = 0.65f),
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) AntiqueGold else OutlineGoldMuted
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable {
                                            audio.onPlayClick()
                                            onSelectAnswer(q.id, optIdx)
                                        }
                                        .testTag("assessment_opt_$optIdx")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(if (isSelected) AntiqueGold else MidnightBlue),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${'A' + optIdx}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (isSelected) CharcoalBlack else SoftGold
                                            )
                                        }
                                        Spacer(Modifier.width(12.dp))
                                        Text(
                                            text = optText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = IvoryWhite,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            BurgundyOutlinedButton(
                                text = "Sebelumnya",
                                onClick = { if (currentIndex > 0) currentIndex-- },
                                modifier = Modifier.weight(1f)
                            )
                            if (currentIndex < questions.lastIndex) {
                                GoldPrimaryButton(
                                    text = "Berikutnya",
                                    onClick = { currentIndex++ },
                                    modifier = Modifier.weight(1f),
                                    testTag = "assessment_next_btn"
                                )
                            } else {
                                GoldPrimaryButton(
                                    text = "Selesaikan Tes",
                                    onClick = { showConfirmSubmit = true },
                                    modifier = Modifier.weight(1f),
                                    testTag = "assessment_finish_btn"
                                )
                            }
                        }

                        if (answeredCount == questions.size && currentIndex < questions.lastIndex) {
                            GoldPrimaryButton(
                                text = "Semua Soal Terjawab — Kumpulkan Tes",
                                onClick = { showConfirmSubmit = true },
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else if (currentIndex < questions.lastIndex) {
                            BurgundyOutlinedButton(
                                text = "Kumpulkan Tes Sekarang ($answeredCount/20)",
                                onClick = { showConfirmSubmit = true },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
        }
    }

    if (showConfirmSubmit) {
        val unanswered = questions.size - answeredCount
        AlertDialog(
            onDismissRequest = { showConfirmSubmit = false },
            containerColor = MidnightBlue,
            titleContentColor = SoftGold,
            textContentColor = IvoryWhite,
            title = { Text("Kumpulkan $titleLabel?") },
            text = {
                Text(
                    if (unanswered > 0) "Masih ada $unanswered soal yang belum terjawab. Setelah dikumpulkan, nilai dihitung otomatis dan kunci pembahasan akan dibuka."
                    else "Seluruh 20 soal telah terjawab. Kumpulkan sekarang untuk melihat nilai dan pembahasan?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmSubmit = false
                        onSubmitTest()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = CharcoalBlack),
                    modifier = Modifier.testTag("assessment_confirm_submit")
                ) { Text("Kumpulkan") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmSubmit = false }) { Text("Periksa Lagi", color = SoftGold) }
            }
        )
    }
}

fun formatDuration(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%02d:%02d".format(m, s)
}
