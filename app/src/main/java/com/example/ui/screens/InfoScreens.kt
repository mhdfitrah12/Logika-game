package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.GameState
import com.example.data.model.LogicalIndicator
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.CharacterPortraitCanvas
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
import com.example.ui.theme.MidnightBlue
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.ParchmentMuted
import com.example.ui.theme.SoftGold

@Composable
fun ProfileScreen(
    gameState: GameState,
    onBack: () -> Unit,
    onSaveProfile: (String, String, String) -> Unit,
    onResetProgress: () -> Unit
) {
    BackHandler { onBack() }

    var code by remember(gameState.profile.participantCode) { mutableStateOf(gameState.profile.participantCode) }
    var alias by remember(gameState.profile.aliasName) { mutableStateOf(gameState.profile.aliasName) }
    var group by remember(gameState.profile.classGroup) { mutableStateOf(gameState.profile.classGroup) }
    var savedBanner by remember { mutableStateOf(false) }
    var confirmReset by remember { mutableStateOf(false) }

    val completedLevels = gameState.levelProgress.values.count { it.completed }
    val totalEvidence = gameState.levelProgress.values.sumOf { it.discoveredEvidenceIds.size }

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Profil Detektif",
                subtitle = "Identitas Peserta & Statistik Progres",
                onBack = onBack
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CharacterPortraitCanvas(
                                portraitId = "detective",
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                CaseBadge(text = "IDENTITAS ANONIM PENELITIAN")
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = gameState.profile.aliasName,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = IvoryWhite
                                )
                                Text(
                                    text = "Kode: ${gameState.profile.participantCode}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SoftGold
                                )
                            }
                        }

                        Spacer(Modifier.height(14.dp))
                        OutlinedTextField(
                            value = code,
                            onValueChange = { code = it; savedBanner = false },
                            label = { Text("Kode Peserta Anonim") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("profile_code_input"),
                            colors = profileTextFieldColors()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = alias,
                            onValueChange = { alias = it; savedBanner = false },
                            label = { Text("Nama Samaran Detektif") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("profile_alias_input"),
                            colors = profileTextFieldColors()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = group,
                            onValueChange = { group = it; savedBanner = false },
                            label = { Text("Kelas / Kelompok PGMI") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("profile_group_input"),
                            colors = profileTextFieldColors()
                        )
                        Spacer(Modifier.height(12.dp))
                        GoldPrimaryButton(
                            text = "Simpan Profil",
                            onClick = {
                                onSaveProfile(code, alias, group)
                                savedBanner = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "profile_save_button"
                        )
                        if (savedBanner) {
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Profil peserta tersimpan di penyimpanan lokal perangkat.",
                                style = MaterialTheme.typography.bodySmall,
                                color = EmeraldLogic
                            )
                        }
                    }

                    DarkAcademiaCard {
                        Text("Statistik Investigasi", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(8.dp))
                        StatRow("Level Terselesaikan", "$completedLevels / 8 Kasus")
                        StatRow("Kartu Bukti Terkumpul", "$totalEvidence / 24 Bukti")
                        StatRow("Total Skor Permainan", "${gameState.totalGameScore} poin")
                        StatRow("Total XP Akademi", "${gameState.totalXp} XP")
                        StatRow("Hint Digunakan", "${gameState.hintsUsed} kali")
                    }

                    DarkAcademiaCard {
                        Text("Lencana Pencapaian", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(8.dp))
                        gameState.achievements.forEach { ach ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (ach.unlocked) DeepSlate else CharcoalBlack.copy(alpha = 0.6f))
                                    .border(1.dp, if (ach.unlocked) AntiqueGold else DeepSlate, RoundedCornerShape(10.dp))
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (ach.unlocked) Icons.Default.EmojiEvents else Icons.Default.Lock,
                                    contentDescription = null,
                                    tint = if (ach.unlocked) AntiqueGold else ParchmentMuted.copy(alpha = 0.45f),
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ach.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = if (ach.unlocked) SoftGold else ParchmentMuted
                                    )
                                    Text(
                                        text = ach.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ParchmentMuted
                                    )
                                }
                                if (ach.unlocked) {
                                    Icon(Icons.Default.Verified, contentDescription = "Terbuka", tint = EmeraldLogic)
                                }
                            }
                        }
                    }

                    BurgundyOutlinedButton(
                        text = "Reset Seluruh Progres Investigasi",
                        onClick = { confirmReset = true },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "profile_reset_button"
                    )
                }
            }
        }
    }

    if (confirmReset) {
        AlertDialog(
            onDismissRequest = { confirmReset = false },
            containerColor = MidnightBlue,
            titleContentColor = SoftGold,
            textContentColor = IvoryWhite,
            title = { Text("Reset Semua Data?") },
            text = { Text("Semua skor game, progres level, catatan jurnal, pretest, dan posttest pada perangkat ini akan dihapus dan dimulai dari awal.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        confirmReset = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonSeal, contentColor = IvoryWhite)
                ) { Text("Ya, Reset") }
            },
            dismissButton = {
                TextButton(onClick = { confirmReset = false }) { Text("Batal", color = SoftGold) }
            }
        )
    }
}

@Composable
fun GuideScreen(
    onBack: () -> Unit,
    onOpenMaterials: () -> Unit
) {
    BackHandler { onBack() }

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Petunjuk Permainan",
                subtitle = "Mekanisme Investigasi & Aturan Evaluasi",
                onBack = onBack,
                onOpenMaterials = onOpenMaterials
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        Text("1. Alur Investigasi Kasus", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "• Kerjakan Pretest (20 soal) terlebih dahulu untuk mengukur kemampuan awal.\n• Buka Peta Dunia (World Map) dan masuki Level 1 hingga Level 8 secara bertahap.\n• Di setiap ruangan: ketuk titik emas (hotspot) untuk menemukan Kartu Bukti, baca kesaksian tokoh/mentor, catat temuan di Detective Journal, lalu selesaikan seluruh tahapan puzzle.\n• Setelah menuntaskan kasus, kerjakan Posttest (20 soal) dan unduh hasil CSV di Dashboard Hasil.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    DarkAcademiaCard {
                        Text("2. Aturan Skor Game, Nyawa & Hint", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "• Menemukan bukti (+15 Skor, +10 XP) dan berbicara dengan saksi (+10 Skor, +10 XP).\n• Menjawab benar tiap tahap puzzle (+50 Skor, +25 XP) serta bonus penuntasan kasus.\n• Nyawa (3 Hati): Kesalahan pada tahap puzzle mengurangi 1 nyawa. Jika nyawa habis (Game Over), Anda dapat langsung menekan 'Ulangi Level' untuk belajar kembali.\n• Hint (Petunjuk): Menggunakan Hint mengurangi 15 poin Skor Game, namun TIDAK memblokir proses belajar Anda.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    DarkAcademiaCard(containerColor = BurgundySurface.copy(alpha = 0.5f), borderColor = CrimsonSeal) {
                        Text("3. Pemisahan Skor Game vs Nilai Tes Akademik", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Skor Game & XP mencerminkan keaktifan eksplorasi dan ketuntasan tantangan dalam permainan. Nilai Pretest & Posttest (skala 0–100) dihitung murni dari ketepatan jawaban pada instrumen tes akademik (tanpa hint dan tanpa pembahasan selama tes berlangsung) sehingga objektif untuk evaluasi pembelajaran.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    DarkAcademiaCard {
                        Text("4. Lima Indikator Kemampuan Berpikir Logis", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(8.dp))
                        LogicalIndicator.entries.forEach { ind ->
                            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                Text(
                                    text = "${ind.code}: ${ind.label}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = AntiqueGold
                                )
                                Text(
                                    text = ind.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ParchmentMuted
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Tentang Media",
                subtitle = "LOGIC ADVENTURE • PGMI",
                onBack = onBack
            )

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        CaseBadge(text = "MEDIA PEMBELAJARAN INTERAKTIF")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "LOGIC ADVENTURE: The Mystery of Lost Logic",
                            style = MaterialTheme.typography.headlineMedium,
                            color = SoftGold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Aplikasi edukasi berbasis investigasi misteri yang dirancang khusus untuk mahasiswa Program Studi Pendidikan Guru Madrasah Ibtidaiyah (PGMI) pada mata kuliah Logika Matematika.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    DarkAcademiaCard {
                        Text("Cakupan Materi & Pedagogi", style = MaterialTheme.typography.titleLarge, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Mengintegrasikan pendekatan gamifikasi detektif, eksplorasi ruangan, dialog kontekstual, papan bukti, jurnal penalaran, dan asesmen Pretest–Posttest berstandar 5 indikator berpikir logis:\n\n1. Proposisi & Nilai Kebenaran\n2. Negasi & Kuantor\n3. Konjungsi (∧) & Disjungsi (∨)\n4. Implikasi (→) & Biimplikasi (↔)\n5. Tabel Kebenaran\n6. Ekuivalensi & Hukum Logika\n7. Aturan Inferensi (MP, MT, Silogisme)\n8. Pemecahan Masalah Terpadu 6 Tahap",
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.75f)) {
                        Text("Privasi & Penyimpanan Data Lokal", style = MaterialTheme.typography.titleMedium, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Aplikasi berjalan sepenuhnya secara luring (offline) tanpa memerlukan akun online atau server eksternal. Data disimpan di penyimpanan lokal perangkat dan dapat diekspor kapan saja menjadi berkas .csv yang valid untuk keperluan evaluasi atau penelitian.",
                            style = MaterialTheme.typography.bodySmall,
                            color = ParchmentMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = ParchmentMuted)
        Text(text = value, style = MaterialTheme.typography.labelLarge, color = IvoryWhite)
    }
}

@Composable
private fun profileTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = AntiqueGold,
    unfocusedBorderColor = OutlineGoldMuted,
    focusedLabelColor = SoftGold,
    unfocusedLabelColor = ParchmentMuted,
    focusedTextColor = IvoryWhite,
    unfocusedTextColor = IvoryWhite,
    cursorColor = AntiqueGold
)
