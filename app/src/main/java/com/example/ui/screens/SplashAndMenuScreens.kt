package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.GameState
import com.example.data.model.Screen
import com.example.ui.components.BurgundyOutlinedButton
import com.example.ui.components.CaseBadge
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.LocalAudioControls
import com.example.ui.components.LogicCrystalCanvas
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
fun SplashScreen(
    onEnterMenu: () -> Unit
) {
    val fade = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        fade.animateTo(1f, animationSpec = tween(750, easing = FastOutSlowInEasing))
    }

    DarkAcademiaBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .alpha(fade.value),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CaseBadge(text = "MEDIA PEMBELAJARAN LOGIKA MATEMATIKA • PGMI")
                Spacer(Modifier.height(24.dp))

                LogicCrystalCanvas(
                    modifier = Modifier.size(190.dp),
                    restoredRatio = 1f
                )

                Spacer(Modifier.height(24.dp))
                Text(
                    text = "LOGIC ADVENTURE",
                    style = MaterialTheme.typography.displayLarge,
                    color = SoftGold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "THE MYSTERY OF LOST LOGIC",
                    style = MaterialTheme.typography.titleMedium,
                    color = IvoryWhite,
                    letterSpacing = MaterialTheme.typography.displayLarge.letterSpacing,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Artefak suci The Logic Crystal telah lenyap dari Logic Academy. Pecahkan 8 kasus misteri berbekal penalaran deduktif untuk memulihkan tatanan pengetahuan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ParchmentMuted,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(32.dp))
                GoldPrimaryButton(
                    text = "Masuk ke Markas Investigasi",
                    onClick = onEnterMenu,
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "splash_enter_button"
                )
            }
        }
    }
}

@Composable
fun MainMenuScreen(
    gameState: GameState,
    storageWarning: String?,
    onNavigate: (Screen) -> Unit,
    onAcknowledgeNotice: () -> Unit
) {
    val completedCount = gameState.levelProgress.values.count { it.completed }
    val progressRatio = completedCount / 8f

    DarkAcademiaBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header Brand + Profile shortcut
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "LOGIC ADVENTURE",
                            style = MaterialTheme.typography.headlineLarge,
                            color = SoftGold
                        )
                        Text(
                            text = "THE MYSTERY OF LOST LOGIC",
                            style = MaterialTheme.typography.labelSmall,
                            color = ParchmentMuted
                        )
                    }

                    val audio = LocalAudioControls.current
                    Surface(
                        color = DeepSlate,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .clickable {
                                audio.onPlayClick()
                                onNavigate(Screen.Profile)
                            }
                            .testTag("menu_profile_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profil Pemain",
                                tint = SoftGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = gameState.profile.aliasName,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = IvoryWhite
                                )
                                Text(
                                    text = gameState.profile.participantCode,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SoftGold
                                )
                            }
                        }
                    }
                }

                if (!storageWarning.isNullOrBlank()) {
                    DarkAcademiaCard(containerColor = BurgundySurface, borderColor = CrimsonSeal) {
                        Text(
                            text = storageWarning,
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryWhite
                        )
                    }
                }

                // Hero Mystery Status Card
                DarkAcademiaCard(
                    containerColor = MidnightBlue,
                    borderColor = AntiqueGold
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LogicCrystalCanvas(
                            modifier = Modifier.size(74.dp),
                            restoredRatio = progressRatio.coerceAtLeast(0.15f)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            CaseBadge(text = "PEMULIHAN KRISTAL: $completedCount / 8 KASUS")
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = if (completedCount == 8) "The Logic Crystal Telah Pulih!"
                                else "Selamat Bertugas, ${gameState.profile.aliasName}",
                                style = MaterialTheme.typography.titleLarge,
                                color = IvoryWhite
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Skor Game: ${gameState.totalGameScore}  •  ${gameState.totalXp} XP  •  Pretest: ${if (gameState.pretestResult.completed) "${gameState.pretestResult.scorePercent}" else "Belum"}",
                                style = MaterialTheme.typography.labelMedium,
                                color = SoftGold
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { progressRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = AntiqueGold,
                        trackColor = CharcoalBlack
                    )
                }

                // Primary 5 Menu Actions
                GoldPrimaryButton(
                    text = "Mulai Investigasi (Peta 8 Kasus)",
                    onClick = { onNavigate(Screen.WorldMap) },
                    modifier = Modifier.fillMaxWidth(),
                    testTag = "menu_start_investigation"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MenuActionTile(
                        title = "Materi",
                        subtitle = "8 Topik & Latihan",
                        icon = Icons.Default.MenuBook,
                        accent = AntiqueGold,
                        modifier = Modifier.weight(1f),
                        testTag = "menu_materials",
                        onClick = { onNavigate(Screen.Materials) }
                    )
                    MenuActionTile(
                        title = "Pretest",
                        subtitle = if (gameState.pretestResult.completed) "Nilai: ${gameState.pretestResult.scorePercent}" else "20 Soal Awal",
                        icon = Icons.Default.Quiz,
                        accent = SoftGold,
                        modifier = Modifier.weight(1f),
                        testTag = "menu_pretest",
                        onClick = { onNavigate(Screen.Pretest) }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MenuActionTile(
                        title = "Petunjuk",
                        subtitle = "Aturan & Indikator",
                        icon = Icons.Default.HelpOutline,
                        accent = IvoryWhite,
                        modifier = Modifier.weight(1f),
                        testTag = "menu_guide",
                        onClick = { onNavigate(Screen.Guide) }
                    )
                    MenuActionTile(
                        title = "Tentang Media",
                        subtitle = "Konteks PGMI",
                        icon = Icons.Default.Info,
                        accent = ParchmentMuted,
                        modifier = Modifier.weight(1f),
                        testTag = "menu_about",
                        onClick = { onNavigate(Screen.About) }
                    )
                }

                // Evaluasi & Posttest Access Row
                DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.72f)) {
                    Text(
                        text = "Evaluasi Akademik & Data Penelitian",
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftGold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Selesaikan investigasi lalu kerjakan Posttest (20 soal) dan unduh laporan CSV dari Dashboard Hasil.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentMuted
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        BurgundyOutlinedButton(
                            text = if (gameState.posttestResult.completed) "Posttest (${gameState.posttestResult.scorePercent})" else "Posttest (20 Soal)",
                            onClick = { onNavigate(Screen.Posttest) },
                            modifier = Modifier.weight(1f),
                            testTag = "menu_posttest"
                        )
                        BurgundyOutlinedButton(
                            text = "Hasil & CSV",
                            onClick = { onNavigate(Screen.Results) },
                            modifier = Modifier.weight(1f),
                            testTag = "menu_results"
                        )
                    }
                }

                // Suasana Audio / Backsound & SFX Controls
                val audio = LocalAudioControls.current
                DarkAcademiaCard(containerColor = DeepSlate.copy(alpha = 0.65f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(
                                imageVector = if (audio.musicEnabled) Icons.Default.MusicNote else Icons.AutoMirrored.Filled.VolumeOff,
                                contentDescription = null,
                                tint = SoftGold
                            )
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "Suasana Audio Misteri",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = SoftGold
                                )
                                Text(
                                    text = if (audio.musicEnabled) "Backsound Dark Academia aktif" else "Backsound dimatikan",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ParchmentMuted
                                )
                            }
                        }
                        Switch(
                            checked = audio.musicEnabled,
                            onCheckedChange = { audio.onToggleMusic() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CharcoalBlack,
                                checkedTrackColor = AntiqueGold,
                                uncheckedThumbColor = ParchmentMuted,
                                uncheckedTrackColor = CharcoalBlack
                            ),
                            modifier = Modifier.testTag("menu_music_switch")
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Efek Suara Petunjuk & Puzzle",
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryWhite
                        )
                        Switch(
                            checked = audio.sfxEnabled,
                            onCheckedChange = { audio.onToggleSfx() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CharcoalBlack,
                                checkedTrackColor = EmeraldLogic,
                                uncheckedThumbColor = ParchmentMuted,
                                uncheckedTrackColor = CharcoalBlack
                            ),
                            modifier = Modifier.testTag("menu_sfx_switch")
                        )
                    }
                    if (audio.musicEnabled) {
                        Spacer(Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Volume",
                                tint = SoftGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Slider(
                                value = audio.musicVolume,
                                onValueChange = audio.onChangeVolume,
                                valueRange = 0.05f..1.0f,
                                colors = SliderDefaults.colors(
                                    thumbColor = AntiqueGold,
                                    activeTrackColor = AntiqueGold,
                                    inactiveTrackColor = CharcoalBlack
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (!gameState.storageNoticeAcknowledged) {
                    DarkAcademiaCard(
                        containerColor = BurgundySurface.copy(alpha = 0.55f),
                        borderColor = CrimsonSeal
                    ) {
                        Text(
                            text = "Catatan Penyimpanan Lokal: Seluruh progres investigasi, catatan jurnal, nilai pretest, dan posttest disimpan secara lokal pada perangkat ini tanpa server online. Gunakan fitur Unduh CSV untuk mencadangkan data penelitian.",
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryWhite
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Tutup Pemberitahuan",
                            style = MaterialTheme.typography.labelLarge,
                            color = SoftGold,
                            modifier = Modifier
                                .clickable { onAcknowledgeNotice() }
                                .padding(vertical = 4.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun MenuActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    val audio = LocalAudioControls.current
    Card(
        modifier = modifier
            .height(92.dp)
            .clickable {
                audio.onPlayClick()
                onClick()
            }
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = DeepSlate.copy(alpha = 0.9f)),
        border = BorderStroke(1.dp, OutlineGoldMuted)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = accent,
                modifier = Modifier.size(24.dp)
            )
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = IvoryWhite,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ParchmentMuted
                )
            }
        }
    }
}
