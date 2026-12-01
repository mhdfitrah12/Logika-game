package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AssessmentRepository
import com.example.data.model.GameState
import com.example.data.model.LogicalIndicator
import com.example.data.storage.LocalStorageManager
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.DetectiveTopBar
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BurgundySurface
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonSeal
import com.example.ui.theme.DeepSlate
import com.example.ui.theme.EmeraldLogic
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.ParchmentMuted
import com.example.ui.theme.SoftGold

@Composable
fun ResultsDashboardScreen(
    gameState: GameState,
    onGenerateCsv: () -> String,
    onOpenPretest: () -> Unit,
    onOpenPosttest: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    var exportFeedback by remember { mutableStateOf<String?>(null) }

    val createCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) {
            try {
                val csvContent = onGenerateCsv()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(csvContent.toByteArray(Charsets.UTF_8))
                }
                exportFeedback = "Berkas CSV penelitian berhasil disimpan ke perangkat!"
            } catch (t: Throwable) {
                exportFeedback = "Gagal menyimpan berkas CSV: ${t.localizedMessage ?: "Kesalahan I/O"}"
            }
        }
    }

    val completedLevels = gameState.levelProgress.values.count { it.completed }
    val progressPercent = (completedLevels * 100) / 8
    val pre = gameState.pretestResult
    val post = gameState.posttestResult
    val diffText = if (pre.completed && post.completed) {
        val diff = post.scorePercent - pre.scorePercent
        if (diff >= 0) "+$diff poin" else "$diff poin"
    } else "Menunggu Pretest & Posttest"

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Hasil & Evaluasi",
                subtitle = "Pemisahan Nilai Tes Akademik & Skor Game",
                onBack = onBack
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Storage Warning Banner
                    DarkAcademiaCard(
                        containerColor = BurgundySurface.copy(alpha = 0.65f),
                        borderColor = CrimsonSeal
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.WarningAmber, contentDescription = null, tint = SoftGold)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Peringatan Penyimpanan Lokal (LocalStorage Perangkat)",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftGold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Seluruh data peserta, skor, catatan jurnal, dan hasil tes hanya tersimpan secara lokal di perangkat dan aplikasi pengguna masing-masing (tidak tersinkronisasi ke server online). Segera tekan 'Unduh CSV' setelah selesai agar data evaluasi aman.",
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryWhite
                        )
                    }

                    // Participant Identity
                    DarkAcademiaCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "${gameState.profile.aliasName} (${gameState.profile.participantCode})",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = SoftGold
                                )
                                Text(
                                    text = "${gameState.profile.classGroup} • ${LocalStorageManager.currentIsoTimestamp()}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ParchmentMuted
                                )
                            }
                            CaseBadge(text = "DATA PESERTA")
                        }
                    }

                    // SECTION 1: ACADEMIC EVALUATION (PRETEST & POSTTEST)
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        CaseBadge(text = "BAGIAN 1 • EVALUASI KEMAMPUAN LOGIKA (AKADEMIK)")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Hasil Tes Kemampuan Berpikir Logis",
                            style = MaterialTheme.typography.headlineMedium,
                            color = IvoryWhite
                        )
                        Text(
                            text = "Dihitung murni dari instrumen Pretest & Posttest (skala 0–100), terpisah dari skor/XP permainan.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ParchmentMuted
                        )
                        Spacer(Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ScoreBox(
                                label = "Nilai Pretest",
                                value = if (pre.completed) "${pre.scorePercent}" else "—",
                                sub = if (pre.completed) "B:${pre.correctCount} S:${pre.wrongCount} • ${formatDuration(pre.durationSeconds)}" else "Belum dikerjakan",
                                modifier = Modifier.weight(1f)
                            )
                            ScoreBox(
                                label = "Nilai Posttest",
                                value = if (post.completed) "${post.scorePercent}" else "—",
                                sub = if (post.completed) "B:${post.correctCount} S:${post.wrongCount} • ${formatDuration(post.durationSeconds)}" else "Belum dikerjakan",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(CharcoalBlack.copy(alpha = 0.7f))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Peningkatan (Posttest - Pretest)", style = MaterialTheme.typography.labelLarge, color = ParchmentMuted)
                            Text(diffText, style = MaterialTheme.typography.titleMedium, color = SoftGold, fontWeight = FontWeight.Bold)
                        }

                        if (pre.completed || post.completed) {
                            Spacer(Modifier.height(12.dp))
                            Text("Perbandingan per Indikator Berpikir Logis:", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                            Spacer(Modifier.height(6.dp))
                            LogicalIndicator.entries.forEach { ind ->
                                val preQs = AssessmentRepository.pretestQuestions.filter { it.indicator == ind }
                                val postQs = AssessmentRepository.posttestQuestions.filter { it.indicator == ind }
                                val preRight = if (pre.completed) preQs.count { pre.selectedAnswers[it.id] == it.correctIndex } else null
                                val postRight = if (post.completed) postQs.count { post.selectedAnswers[it.id] == it.correctIndex } else null

                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("${ind.code}: ${ind.shortLabel}", style = MaterialTheme.typography.bodySmall, color = IvoryWhite)
                                    Text(
                                        text = "Pre: ${preRight?.let { "$it/4" } ?: "-"}  |  Post: ${postRight?.let { "$it/4" } ?: "-"}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SoftGold
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            BurgundyOutlinedButton(
                                text = if (pre.completed) "Lihat Pembahasan Pretest" else "Mulai Pretest",
                                onClick = onOpenPretest,
                                modifier = Modifier.weight(1f)
                            )
                            BurgundyOutlinedButton(
                                text = if (post.completed) "Lihat Pembahasan Posttest" else "Mulai Posttest",
                                onClick = onOpenPosttest,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // SECTION 2: GAME PROGRESSION & XP
                    DarkAcademiaCard(borderColor = OutlineGoldMuted) {
                        CaseBadge(
                            text = "BAGIAN 2 • PROGRES & SKOR PERMAINAN",
                            backgroundColor = DeepSlate,
                            borderColor = OutlineGoldMuted
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Catatan Investigasi Logic Academy",
                            style = MaterialTheme.typography.headlineMedium,
                            color = IvoryWhite
                        )
                        Spacer(Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ScoreBox(
                                label = "Skor Game",
                                value = "${gameState.totalGameScore}",
                                sub = "${gameState.totalXp} XP terkumpul",
                                modifier = Modifier.weight(1f)
                            )
                            ScoreBox(
                                label = "Progres Kasus",
                                value = "$completedLevels / 8",
                                sub = "$progressPercent% wilayah tuntas",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { completedLevels / 8f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = AntiqueGold,
                            trackColor = CharcoalBlack
                        )
                        Spacer(Modifier.height(10.dp))
                        ResultDetailLine("Langkah Puzzle Benar", "${gameState.totalCorrectSteps} langkah")
                        ResultDetailLine("Langkah Puzzle Salah", "${gameState.totalWrongSteps} kesalahan")
                        ResultDetailLine("Hint Digunakan", "${gameState.hintsUsed} kali")
                        ResultDetailLine("Total Waktu Investigasi", formatDuration(gameState.totalPlaySeconds))

                        val finalReasoning = gameState.levelProgress[8]?.finalReasoningText
                        if (!finalReasoning.isNullOrBlank()) {
                            Spacer(Modifier.height(10.dp))
                            Text("Penalaran Tertulis Final Mystery:", style = MaterialTheme.typography.labelLarge, color = SoftGold)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = finalReasoning,
                                style = MaterialTheme.typography.bodySmall,
                                color = IvoryWhite,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CharcoalBlack.copy(alpha = 0.7f))
                                    .padding(10.dp)
                            )
                        }
                    }

                    // SECTION 3: EXPORT CSV
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        Text(
                            text = "Ekspor Data Penelitian (.CSV)",
                            style = MaterialTheme.typography.titleLarge,
                            color = SoftGold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Menghasilkan berkas .csv berformat standar dengan kolom lengkap: kode peserta, tanggal & waktu, nilai pretest, nilai posttest, skor game & XP, benar/salah, waktu pengerjaan, dan progres level.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ParchmentMuted
                        )
                        Spacer(Modifier.height(12.dp))
                        GoldPrimaryButton(
                            text = "Unduh CSV (.csv)",
                            onClick = {
                                val safeCode = gameState.profile.participantCode.replace(Regex("[^A-Za-z0-9_-]"), "_")
                                createCsvLauncher.launch("logic_adventure_${safeCode}.csv")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "download_csv_button"
                        )
                        Spacer(Modifier.height(8.dp))
                        BurgundyOutlinedButton(
                            text = "Bagikan CSV ke Aplikasi Lain",
                            onClick = {
                                val csv = onGenerateCsv()
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/csv"
                                    putExtra(Intent.EXTRA_SUBJECT, "Data Hasil Logic Adventure - ${gameState.profile.participantCode}")
                                    putExtra(Intent.EXTRA_TEXT, csv)
                                }
                                context.startActivity(Intent.createChooser(sendIntent, "Bagikan Data CSV"))
                            },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "share_csv_button"
                        )

                        if (!exportFeedback.isNullOrBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = exportFeedback!!,
                                style = MaterialTheme.typography.bodySmall,
                                color = EmeraldLogic
                            )
                        }
                    }

                    Spacer(Modifier.height(18.dp))
                }
            }
        }
    }
}

@Composable
private fun ScoreBox(
    label: String,
    value: String,
    sub: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(CharcoalBlack.copy(alpha = 0.72f))
            .border(1.dp, OutlineGoldMuted, RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = ParchmentMuted)
        Spacer(Modifier.height(4.dp))
        Text(text = value, style = MaterialTheme.typography.displayMedium, color = SoftGold)
        Spacer(Modifier.height(2.dp))
        Text(text = sub, style = MaterialTheme.typography.labelSmall, color = IvoryWhite)
    }
}

@Composable
private fun ResultDetailLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = ParchmentMuted)
        Text(value, style = MaterialTheme.typography.labelMedium, color = IvoryWhite)
    }
}
