package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.LevelsRepository
import com.example.data.content.MaterialsRepository
import com.example.data.model.GameState
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.Burgundy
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsModalSheet(
    initialTopicIndex: Int = 0,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedTopicIdx by remember { mutableIntStateOf(initialTopicIndex.coerceIn(0, MaterialsRepository.topics.lastIndex)) }
    val topic = MaterialsRepository.topics[selectedTopicIdx]

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MidnightBlue,
        contentColor = IvoryWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.86f)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Referensi Cepat Materi",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SoftGold
                    )
                    Text(
                        text = "Logika Matematika PGMI — Buka kapan saja",
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentMuted
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Tutup", tint = SoftGold)
                }
            }

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MaterialsRepository.topics.forEachIndexed { idx, item ->
                    val selected = idx == selectedTopicIdx
                    Surface(
                        color = if (selected) AntiqueGold else DeepSlate,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (selected) SoftGold else OutlineGoldMuted),
                        modifier = Modifier.clickable { selectedTopicIdx = idx }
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

            Spacer(Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.7f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = SoftGold,
                            modifier = Modifier.weight(1f)
                        )
                        CaseBadge(text = topic.symbolBadge)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = topic.definition,
                        style = MaterialTheme.typography.bodyMedium,
                        color = IvoryWhite
                    )
                }

                DarkAcademiaCard(containerColor = DeepSlate.copy(alpha = 0.7f)) {
                    Text("Simbol & Makna", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                    Spacer(Modifier.height(6.dp))
                    topic.symbolsGuide.forEach { (sym, desc) ->
                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                            Text(
                                text = sym,
                                style = MaterialTheme.typography.labelMedium,
                                color = SoftGold,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.width(120.dp)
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

                DarkAcademiaCard(containerColor = DeepSlate.copy(alpha = 0.7f)) {
                    Text("Rumus & Aturan Kunci", style = MaterialTheme.typography.titleMedium, color = AntiqueGold)
                    Spacer(Modifier.height(6.dp))
                    topic.formulas.forEach { f ->
                        Text(
                            text = "• $f",
                            style = MaterialTheme.typography.labelMedium,
                            color = SoftGold,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    topic.rules.forEach { r ->
                        Text(
                            text = r,
                            style = MaterialTheme.typography.bodySmall,
                            color = ParchmentMuted,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }

                DarkAcademiaCard(containerColor = BurgundySurface.copy(alpha = 0.5f), borderColor = CrimsonSeal) {
                    Text("Contoh Kasus", style = MaterialTheme.typography.titleMedium, color = SoftGold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = topic.exampleCase,
                        style = MaterialTheme.typography.bodyMedium,
                        color = IvoryWhite
                    )
                }

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InvestigationBoardSheet(
    gameState: GameState,
    focusLevelId: Int? = null,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val levelsToShow = if (focusLevelId != null) {
        LevelsRepository.levels.filter { it.id == focusLevelId }
    } else {
        LevelsRepository.levels
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MidnightBlue,
        contentColor = IvoryWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.86f)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Papan Investigasi Bukti",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SoftGold
                    )
                    val totalCollected = gameState.levelProgress.values.sumOf { it.discoveredEvidenceIds.size }
                    val totalPossible = LevelsRepository.levels.sumOf { it.evidenceList.size }
                    Text(
                        text = "$totalCollected dari $totalPossible kartu bukti telah disematkan",
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentMuted
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Tutup", tint = SoftGold)
                }
            }

            Spacer(Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(levelsToShow) { level ->
                    val lp = gameState.levelProgress[level.id]
                    val foundIds = lp?.discoveredEvidenceIds ?: emptySet()
                    DarkAcademiaCard(
                        containerColor = CharcoalBlack.copy(alpha = 0.72f),
                        borderColor = if (lp?.completed == true) EmeraldLogic else OutlineGoldMuted
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${level.codeName}: ${level.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = SoftGold
                            )
                            CaseBadge(
                                text = "${foundIds.size}/${level.evidenceList.size} Bukti",
                                backgroundColor = if (foundIds.size == level.evidenceList.size) EmeraldLogic.copy(alpha = 0.25f) else BurgundySurface
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        level.evidenceList.forEach { ev ->
                            val isFound = foundIds.contains(ev.id)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isFound) DeepSlate else CharcoalBlack)
                                    .border(
                                        1.dp,
                                        if (isFound) AntiqueGold.copy(alpha = 0.6f) else DeepSlate,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .padding(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(if (isFound) CrimsonSeal else DeepSlate),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (isFound) Icons.Default.PushPin else Icons.Default.Search,
                                        contentDescription = null,
                                        tint = IvoryWhite,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = if (isFound) ev.title else "Bukti Belum Ditemukan",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (isFound) IvoryWhite else ParchmentMuted.copy(alpha = 0.6f)
                                        )
                                        if (isFound) {
                                            Text(
                                                text = ev.symbolTag,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = SoftGold
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(3.dp))
                                    Text(
                                        text = if (isFound) "${ev.summary}\nPetunjuk Logika: ${ev.logicClue}"
                                        else "Periksa titik emas di Ruang TKP ${level.title} untuk membuka bukti ini.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isFound) ParchmentMuted else ParchmentMuted.copy(alpha = 0.5f)
                                    )
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(20.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetectiveJournalSheet(
    gameState: GameState,
    activeLevelId: Int,
    onScratchpadChange: (Int, String) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val levelNote = gameState.levelProgress[activeLevelId]?.scratchpadNote ?: ""
    val levelTitle = LevelsRepository.levels.find { it.id == activeLevelId }?.title ?: "Investigasi Umum"

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MidnightBlue,
        contentColor = IvoryWhite
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.86f)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Detective Journal",
                        style = MaterialTheme.typography.headlineMedium,
                        color = SoftGold
                    )
                    Text(
                        text = "Catatan kronologis & coretan penalaran ($levelTitle)",
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentMuted
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Tutup", tint = SoftGold)
                }
            }

            Spacer(Modifier.height(10.dp))

            // Per-case persistent scratchpad
            DarkAcademiaCard(containerColor = CharcoalBlack.copy(alpha = 0.8f), borderColor = AntiqueGold) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.EditNote, contentDescription = null, tint = AntiqueGold)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Catatan Pribadi Kasus (Tersimpan Otomatis)",
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftGold
                    )
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = levelNote,
                    onValueChange = { onScratchpadChange(activeLevelId, it) },
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    placeholder = {
                        Text(
                            "Tuliskan proposisi (p, q, r), sketsa tabel kebenaran, atau dugaan kesimpulan Anda di sini...",
                            color = ParchmentMuted.copy(alpha = 0.55f)
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AntiqueGold,
                        unfocusedBorderColor = OutlineGoldMuted,
                        focusedTextColor = IvoryWhite,
                        unfocusedTextColor = IvoryWhite,
                        cursorColor = AntiqueGold
                    )
                )
            }

            Spacer(Modifier.height(12.dp))
            Text(
                text = "Jejak Petunjuk Kronologis",
                style = MaterialTheme.typography.titleMedium,
                color = SoftGold
            )
            Spacer(Modifier.height(6.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val sorted = gameState.journalEntries.reversed()
                if (sorted.isEmpty()) {
                    item {
                        Text(
                            text = "Belum ada entri jurnal. Mulailah memeriksa hotspot di ruang kasus.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ParchmentMuted
                        )
                    }
                } else {
                    items(sorted) { entry ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(DeepSlate.copy(alpha = 0.65f))
                                .padding(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = entry.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SoftGold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = entry.timestampLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ParchmentMuted
                                )
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = entry.detail,
                                style = MaterialTheme.typography.bodySmall,
                                color = IvoryWhite
                            )
                        }
                    }
                }
                item { Spacer(Modifier.height(20.dp)) }
            }
        }
    }
}
