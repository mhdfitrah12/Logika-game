package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.Burgundy
import com.example.ui.theme.BurgundySurface
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonSeal
import com.example.ui.theme.DarkNavy
import com.example.ui.theme.DeepSlate
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MidnightBlue
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.ParchmentMuted
import com.example.ui.theme.SoftGold

data class AudioControlsState(
    val musicEnabled: Boolean = true,
    val sfxEnabled: Boolean = true,
    val musicVolume: Float = 0.6f,
    val onToggleMusic: () -> Unit = {},
    val onToggleSfx: () -> Unit = {},
    val onChangeVolume: (Float) -> Unit = {},
    val onPlayClick: () -> Unit = {},
    val onPlayCorrect: () -> Unit = {},
    val onPlayWrong: () -> Unit = {}
)

val LocalAudioControls = staticCompositionLocalOf { AudioControlsState() }

@Composable
fun DarkAcademiaBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CharcoalBlack, DarkNavy, MidnightBlue)
                )
            )
    ) {
        content()
    }
}

@Composable
fun DarkAcademiaCard(
    modifier: Modifier = Modifier,
    borderColor: Color = OutlineGoldMuted,
    containerColor: Color = MidnightBlue.copy(alpha = 0.94f),
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun GoldPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    playClickSound: Boolean = true,
    testTag: String = ""
) {
    val audio = LocalAudioControls.current
    Button(
        onClick = {
            if (playClickSound) audio.onPlayClick()
            onClick()
        },
        enabled = enabled,
        modifier = modifier
            .height(50.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = AntiqueGold,
            contentColor = CharcoalBlack,
            disabledContainerColor = DeepSlate,
            disabledContentColor = ParchmentMuted.copy(alpha = 0.5f)
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun BurgundyOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    playClickSound: Boolean = true,
    testTag: String = ""
) {
    val audio = LocalAudioControls.current
    OutlinedButton(
        onClick = {
            if (playClickSound) audio.onPlayClick()
            onClick()
        },
        modifier = modifier
            .height(48.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.2.dp, AntiqueGold.copy(alpha = 0.7f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = DeepSlate.copy(alpha = 0.55f),
            contentColor = IvoryWhite
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun CaseBadge(
    text: String,
    backgroundColor: Color = BurgundySurface,
    textColor: Color = SoftGold,
    borderColor: Color = CrimsonSeal
) {
    Surface(
        color = backgroundColor,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetectiveTopBar(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    onOpenMaterials: (() -> Unit)? = null,
    onOpenJournal: (() -> Unit)? = null,
    onOpenBoard: (() -> Unit)? = null,
    showHudStats: Boolean = false,
    score: Int = 0,
    xp: Int = 0,
    lives: Int = 3,
    maxLives: Int = 3
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(CharcoalBlack.copy(alpha = 0.92f))
    ) {
            val audio = LocalAudioControls.current
            TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                titleContentColor = IvoryWhite
            ),
            navigationIcon = {
                if (onBack != null) {
                    IconButton(
                        onClick = {
                            audio.onPlayClick()
                            onBack()
                        },
                        modifier = Modifier.testTag("top_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = SoftGold
                        )
                    }
                }
            },
            title = {
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = IvoryWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = SoftGold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            },
            actions = {
                if (onOpenBoard != null) {
                    IconButton(
                        onClick = {
                            audio.onPlayClick()
                            onOpenBoard()
                        },
                        modifier = Modifier.testTag("open_board_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FolderSpecial,
                            contentDescription = "Papan Investigasi",
                            tint = SoftGold
                        )
                    }
                }
                if (onOpenJournal != null) {
                    IconButton(
                        onClick = {
                            audio.onPlayClick()
                            onOpenJournal()
                        },
                        modifier = Modifier.testTag("open_journal_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = "Detective Journal",
                            tint = SoftGold
                        )
                    }
                }
                if (onOpenMaterials != null) {
                    IconButton(
                        onClick = {
                            audio.onPlayClick()
                            onOpenMaterials()
                        },
                        modifier = Modifier.testTag("open_materials_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Buka Materi Logika",
                            tint = AntiqueGold
                        )
                    }
                }
                IconButton(
                    onClick = {
                        audio.onPlayClick()
                        audio.onToggleMusic()
                    },
                    modifier = Modifier.testTag("topbar_music_toggle")
                ) {
                    Icon(
                        imageVector = if (audio.musicEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeOff,
                        contentDescription = if (audio.musicEnabled) "Matikan Backsound" else "Nyalakan Backsound",
                        tint = if (audio.musicEnabled) SoftGold else ParchmentMuted
                    )
                }
            }
        )

        if (showHudStats) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MidnightBlue.copy(alpha = 0.85f))
                    .border(0.5.dp, OutlineGoldMuted.copy(alpha = 0.45f))
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Stars,
                        contentDescription = null,
                        tint = AntiqueGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Skor: $score  •  $xp XP",
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftGold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    for (i in 1..maxLives) {
                        Icon(
                            imageVector = if (i <= lives) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Nyawa",
                            tint = if (i <= lives) CrimsonSeal else ParchmentMuted.copy(alpha = 0.4f),
                            modifier = Modifier
                                .size(18.dp)
                                .padding(horizontal = 1.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SafeErrorFallbackScreen(
    errorMessage: String,
    onRecover: () -> Unit
) {
    DarkAcademiaBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            DarkAcademiaCard(borderColor = CrimsonSeal) {
                CaseBadge(text = "PEMULIHAN SISTEM")
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Terjadi Gangguan Tak Terduga",
                    style = MaterialTheme.typography.headlineMedium,
                    color = IvoryWhite
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Aplikasi tetap aman. Data investigasi Anda tetap terlindungi di penyimpanan lokal. Detail: $errorMessage",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ParchmentMuted
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onRecover,
                    colors = ButtonDefaults.buttonColors(containerColor = AntiqueGold, contentColor = CharcoalBlack),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Kembali ke Menu Utama")
                }
            }
        }
    }
}
