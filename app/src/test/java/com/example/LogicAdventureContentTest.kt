package com.example

import com.example.data.content.AssessmentRepository
import com.example.data.content.LevelsRepository
import com.example.data.content.MaterialsRepository
import com.example.data.model.ChallengeStep
import com.example.data.model.GameState
import com.example.data.model.LogicalIndicator
import com.example.data.model.PlayerProfile
import com.example.data.storage.LocalStorageManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LogicAdventureContentTest {

    @Test
    fun pretestAndPosttestHave20DistinctQuestionsBalancedAcrossIndicators() {
        val pre = AssessmentRepository.pretestQuestions
        val post = AssessmentRepository.posttestQuestions

        assertEquals(20, pre.size)
        assertEquals(20, post.size)

        val preTexts = pre.map { it.questionText.trim() }.toSet()
        val postTexts = post.map { it.questionText.trim() }.toSet()
        assertEquals(20, preTexts.size)
        assertEquals(20, postTexts.size)
        assertTrue("Pretest dan Posttest harus berbeda", preTexts.intersect(postTexts).isEmpty())

        LogicalIndicator.entries.forEach { ind ->
            assertEquals("Pretest ${ind.code}", 4, pre.count { it.indicator == ind })
            assertEquals("Posttest ${ind.code}", 4, post.count { it.indicator == ind })
        }
    }

    @Test
    fun levelsHave8CasesAndLevel8Has6StructuredStagesIncludingOpenReasoning() {
        val levels = LevelsRepository.levels
        assertEquals(8, levels.size)
        assertEquals(8, MaterialsRepository.topics.size)

        levels.forEach { level ->
            assertTrue("Hotspot di level ${level.id}", level.hotspots.size >= 3)
            assertTrue("Evidence di level ${level.id}", level.evidenceList.size >= 3)
            assertTrue("Steps di level ${level.id}", level.steps.size >= 3)
        }

        val finalLevel = levels.last()
        assertTrue(finalLevel.isFinalMystery)
        assertEquals(6, finalLevel.steps.size)
        assertTrue(finalLevel.steps.last() is ChallengeStep.OpenReasoning)
    }

    @Test
    fun csvExportProducesValidHeadersAndEscapedValues() {
        val state = GameState(
            profile = PlayerProfile(
                participantCode = "PGMI-007",
                aliasName = "Detektif \"Alya\"",
                classGroup = "PGMI A, Smt 3"
            ),
            totalGameScore = 450,
            totalXp = 600
        )
        val csv = LocalStorageManager.generateResearchCsv(state)
        val lines = csv.trim().lines()
        assertEquals(2, lines.size)
        assertTrue(lines[0].startsWith("kode_peserta,nama_samaran,kelas_kelompok"))
        assertTrue(lines[1].contains("PGMI-007"))
        assertTrue(lines[1].contains("\"Detektif \"\"Alya\"\"\""))
        assertTrue(lines[1].contains("\"PGMI A, Smt 3\""))
    }
}
