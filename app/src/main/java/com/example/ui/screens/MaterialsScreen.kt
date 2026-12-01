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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.MaterialsRepository
import com.example.ui.components.CaseBadge
import com.example.ui.components.DarkAcademiaBackground
import com.example.ui.components.DarkAcademiaCard
import com.example.ui.components.DetectiveTopBar
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.LocalAudioControls
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BurgundySurface
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonSeal
import com.example.ui.theme.DeepSlate
import com.example.ui.theme.EmeraldLogic
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.ParchmentMuted
import com.example.ui.theme.SoftGold

@Composable
fun MaterialsScreen(
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    var selectedTopicIdx by remember { mutableIntStateOf(0) }
    val selectedOptionMap = remember { mutableStateMapOf<String, Int>() }
    val checkedTopicMap = remember { mutableStateMapOf<String, Boolean>() }

    val topic = MaterialsRepository.topics[selectedTopicIdx]
    val selectedOption = selectedOptionMap[topic.id]
    val isChecked = checkedTopicMap[topic.id] == true
    val audio = LocalAudioControls.current

    DarkAcademiaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            DetectiveTopBar(
                title = "Materi Logika Matematika",
                subtitle = "Pengertian • Simbol • Rumus • Aturan • Contoh • Latihan",
                onBack = onBack
            )

            // Topic selector ribbon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CharcoalBlack.copy(alpha = 0.7f))
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MaterialsRepository.topics.forEachIndexed { idx, item ->
                    val selected = idx == selectedTopicIdx
                    Surface(
                        color = if (selected) AntiqueGold else DeepSlate,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (selected) SoftGold else OutlineGoldMuted),
                        modifier = Modifier
                            .clickable {
                                audio.onPlayClick()
                                selectedTopicIdx = idx
                            }
                            .testTag("material_tab_${item.order}")
                    ) {
                        Text(
                            text = "${item.order}. ${item.title}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) CharcoalBlack else IvoryWhite,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 760.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Pengertian
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${topic.order}. ${topic.title}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SoftGold,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(8.dp))
                            CaseBadge(text = topic.symbolBadge)
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("Pengertian", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = topic.definition,
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    // Simbol
                    DarkAcademiaCard {
                        Text("Simbol & Notasi", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                        Spacer(Modifier.height(8.dp))
                        topic.symbolsGuide.forEach { (sym, desc) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CharcoalBlack.copy(alpha = 0.55f))
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = sym,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = SoftGold,
                                    modifier = Modifier.width(126.dp)
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = IvoryWhite,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // Rumus & Aturan
                    DarkAcademiaCard {
                        Text("Rumus & Pola Penting", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                        Spacer(Modifier.height(6.dp))
                        topic.formulas.forEach { f ->
                            Text(
                                text = "• $f",
                                style = MaterialTheme.typography.labelMedium,
                                color = SoftGold,
                                modifier = Modifier.padding(vertical = 3.dp)
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("Aturan Penerapan", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                        Spacer(Modifier.height(6.dp))
                        topic.rules.forEach { r ->
                            Text(
                                text = r,
                                style = MaterialTheme.typography.bodyMedium,
                                color = ParchmentMuted,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }

                    // Contoh
                    DarkAcademiaCard(
                        containerColor = BurgundySurface.copy(alpha = 0.52f),
                        borderColor = CrimsonSeal
                    ) {
                        Text("Contoh Konteks PGMI / Investigasi", style = MaterialTheme.typography.titleMedium, color = SoftGold)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = topic.exampleCase,
                            style = MaterialTheme.typography.bodyMedium,
                            color = IvoryWhite
                        )
                    }

                    // Latihan Interaktif Mini
                    DarkAcademiaCard(borderColor = AntiqueGold) {
                        CaseBadge(text = "LATIHAN MANDIRI TOPIK ${topic.order}")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = topic.miniPracticeQuestion,
                            style = MaterialTheme.typography.titleMedium,
                            color = IvoryWhite
                        )
                        Spacer(Modifier.height(10.dp))

                        topic.miniPracticeOptions.forEachIndexed { idx, opt ->
                            val isChosen = selectedOption == idx
                            val isCorrect = idx == topic.miniPracticeCorrectIndex
                            val bg = when {
                                isChecked && isCorrect -> EmeraldSurface
                                isChecked && isChosen && !isCorrect -> BurgundySurface
                                isChosen -> DeepSlate
                                else -> CharcoalBlack.copy(alpha = 0.65f)
                            }
                            val border = when {
                                isChecked && isCorrect -> EmeraldLogic
                                isChecked && isChosen && !isCorrect -> CrimsonSeal
                                isChosen -> AntiqueGold
                                else -> OutlineGoldMuted
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bg)
                                    .border(1.dp, border, RoundedCornerShape(10.dp))
                                    .clickable {
                                        audio.onPlayClick()
                                        selectedOptionMap[topic.id] = idx
                                        checkedTopicMap[topic.id] = false
                                    }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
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
                                if (isChecked && isCorrect) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "Benar", tint = EmeraldLogic)
                                } else if (isChecked && isChosen && !isCorrect) {
                                    Icon(Icons.Default.Cancel, contentDescription = "Salah", tint = CrimsonSeal)
                                }
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        GoldPrimaryButton(
                            text = "Periksa Jawaban Latihan",
                            onClick = {
                                checkedTopicMap[topic.id] = true
                                if (selectedOption == topic.miniPracticeCorrectIndex) {
                                    audio.onPlayCorrect()
                                } else {
                                    audio.onPlayWrong()
                                }
                            },
                            enabled = selectedOption != null,
                            playClickSound = false,
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "material_check_practice"
                        )

                        if (isChecked && selectedOption != null) {
                            val right = selectedOption == topic.miniPracticeCorrectIndex
                            Spacer(Modifier.height(10.dp))
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (right) EmeraldSurface else BurgundySurface)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = if (right) "Tepat! Pemahaman Anda benar." else "Belum tepat. Perhatikan pembahasannya:",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (right) EmeraldLogic else SoftGold
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = topic.miniPracticeExplanation,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = IvoryWhite
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                }
            }
        }
    }
}
