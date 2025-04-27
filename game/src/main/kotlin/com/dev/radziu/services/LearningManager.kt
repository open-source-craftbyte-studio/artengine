package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.eventManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.PlayerLearned
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.config

var learningManager = LearningManager()

class LearningManager {
    var learnedGraphics = 0
    var learnedProgramming = 0
    var learnedDesign = 0

    var isExamGraphicOneDone = false
    var isExamGraphicTwoDone = false
    var isExamGraphicThreeDone = false
    var examGraphicOneMark = 0
    var examGraphicTwoMark = 0
    var examGraphicThreeMark = 0

    var isExamProgrammingOneDone = false
    var isExamProgrammingTwoDone = false
    var isExamProgrammingThreeDone = false
    var examProgrammingOneMark = 0
    var examProgrammingTwoMark = 0
    var examProgrammingThreeMark = 0

    var isExamDesignOneDone = false
    var isExamDesignTwoDone = false
    var isExamDesignThreeDone = false
    var examDesignOneMark = 0
    var examDesignTwoMark = 0
    var examDesignThreeMark = 0

    fun getAverageMark(): Double {
        val marks = listOf(
            examGraphicOneMark, examGraphicTwoMark, examGraphicThreeMark,
            examProgrammingOneMark, examProgrammingTwoMark, examProgrammingThreeMark,
            examDesignOneMark, examDesignTwoMark, examDesignThreeMark
        ).filter { it > 0 }

        val avg = if (marks.isNotEmpty()) marks.average() else 2.0
        return String.format("%.2f", avg.coerceIn(2.0, 5.5)).toDouble()
    }

    fun passExam(type: String, minMaterialCap: Int, maxMaterialCap: Int) {
        val (isExamDone, examMark, knowledge) = when (type) {
            "graphic1" -> Triple(::isExamGraphicOneDone, ::examGraphicOneMark, learnedGraphics)
            "graphic2" -> Triple(::isExamGraphicTwoDone, ::examGraphicTwoMark, learnedGraphics)
            "graphic3" -> Triple(::isExamGraphicThreeDone, ::examGraphicThreeMark, learnedGraphics)
            "programming1" -> Triple(::isExamProgrammingOneDone, ::examProgrammingOneMark, learnedProgramming)
            "programming2" -> Triple(::isExamProgrammingTwoDone, ::examProgrammingTwoMark, learnedProgramming)
            "programming3" -> Triple(::isExamProgrammingThreeDone, ::examProgrammingThreeMark, learnedProgramming)
            "design1" -> Triple(::isExamDesignOneDone, ::examDesignOneMark, learnedDesign)
            "design2" -> Triple(::isExamDesignTwoDone, ::examDesignTwoMark, learnedDesign)
            "design3" -> Triple(::isExamDesignThreeDone, ::examDesignThreeMark, learnedDesign)
            else -> return
        }

        val minGrade = minMaterialCap
        val middleGrade = minMaterialCap + (maxMaterialCap - minMaterialCap) / 2
        val maxGrade = maxMaterialCap

        val mark = when {
            knowledge >= maxGrade -> 5
            knowledge >= middleGrade -> 4
            knowledge >= minGrade -> 3
            else -> 2
        }

        isExamDone.set(true)
        examMark.set(mark)
    }

    fun getExamResult(type: String): Pair<Boolean, Int> = when (type) {
        "graphic1" -> isExamGraphicOneDone to examGraphicOneMark
        "graphic2" -> isExamGraphicTwoDone to examGraphicTwoMark
        "graphic3" -> isExamGraphicThreeDone to examGraphicThreeMark
        "programming1" -> isExamProgrammingOneDone to examProgrammingOneMark
        "programming2" -> isExamProgrammingTwoDone to examProgrammingTwoMark
        "programming3" -> isExamProgrammingThreeDone to examProgrammingThreeMark
        "design1" -> isExamDesignOneDone to examDesignOneMark
        "design2" -> isExamDesignTwoDone to examDesignTwoMark
        "design3" -> isExamDesignThreeDone to examDesignThreeMark
        else -> false to 0
    }

    fun startLearning(scene: GameScene, type: Int) {
        soundMixer.playLearnSound()
        (scene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.t("unique.learning")) {
            when (type) {
                1 -> learningManager.learGraphic()
                2 -> learningManager.learProgramming()
                3 -> learningManager.learDesign()
            }

            playerStats.useEnergy(config.energyToLearn)
            val totalMinutes = (2 * 60 + 30) - playerStats.skillTree.learningLvl
            val newHours = totalMinutes / 60
            val newMinutes = totalMinutes % 60

            playerStats.addExp(config.learnExp)
            timeManager.skipTime(newHours, newMinutes)
        }
    }

    fun learGraphic() {
        learnedGraphics += (playerStats.skillTree.learningLvl * config.commonLearnMultiplayer) + playerStats.skillTree.graphicsLvl + 1
        eventManager.emit(PlayerLearned(learnedGraphics, i18n.t("unique.graphic_design_material")))
    }

    fun learProgramming() {
        learnedProgramming += (playerStats.skillTree.learningLvl * config.commonLearnMultiplayer) + playerStats.skillTree.programmingLvl + 1
        eventManager.emit(PlayerLearned(learnedProgramming, i18n.t("unique.programming_material")))
    }

    fun learDesign() {
        learnedDesign += (playerStats.skillTree.learningLvl * config.commonLearnMultiplayer) + playerStats.skillTree.gameDesignLvl + 1
        eventManager.emit(PlayerLearned(learnedDesign, i18n.t("unique.design_material")))
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "learningManager.learnedGraphics", learnedGraphics.toString())
        saveManager.saveData(fileName, "learningManager.learnedProgramming", learnedProgramming.toString())
        saveManager.saveData(fileName, "learningManager.learnedDesign", learnedDesign.toString())

        saveManager.saveData(fileName, "learningManager.isExamGraphicOneDone", isExamGraphicOneDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamGraphicTwoDone", isExamGraphicTwoDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamGraphicThreeDone", isExamGraphicThreeDone.toString())
        saveManager.saveData(fileName, "learningManager.examGraphicOneMark", examGraphicOneMark.toString())
        saveManager.saveData(fileName, "learningManager.examGraphicTwoMark", examGraphicTwoMark.toString())
        saveManager.saveData(fileName, "learningManager.examGraphicThreeMark", examGraphicThreeMark.toString())

        saveManager.saveData(fileName, "learningManager.isExamProgrammingOneDone", isExamProgrammingOneDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamProgrammingTwoDone", isExamProgrammingTwoDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamProgrammingThreeDone", isExamProgrammingThreeDone.toString())
        saveManager.saveData(fileName, "learningManager.examProgrammingOneMark", examProgrammingOneMark.toString())
        saveManager.saveData(fileName, "learningManager.examProgrammingTwoMark", examProgrammingTwoMark.toString())
        saveManager.saveData(fileName, "learningManager.examProgrammingThreeMark", examProgrammingThreeMark.toString())

        saveManager.saveData(fileName, "learningManager.isExamDesignOneDone", isExamDesignOneDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamDesignTwoDone", isExamDesignTwoDone.toString())
        saveManager.saveData(fileName, "learningManager.isExamDesignThreeDone", isExamDesignThreeDone.toString())
        saveManager.saveData(fileName, "learningManager.examDesignOneMark", examDesignOneMark.toString())
        saveManager.saveData(fileName, "learningManager.examDesignTwoMark", examDesignTwoMark.toString())
        saveManager.saveData(fileName, "learningManager.examDesignThreeMark", examDesignThreeMark.toString())
    }

    fun load(fileName: String) {
        learnedGraphics = saveManager.loadData(fileName, "learningManager.learnedGraphics")?.toInt() ?: 0
        learnedProgramming = saveManager.loadData(fileName, "learningManager.learnedProgramming")?.toInt() ?: 0
        learnedDesign = saveManager.loadData(fileName, "learningManager.learnedDesign")?.toInt() ?: 0

        isExamGraphicOneDone = saveManager.loadData(fileName, "learningManager.isExamGraphicOneDone")?.toBoolean() == true
        isExamGraphicTwoDone = saveManager.loadData(fileName, "learningManager.isExamGraphicTwoDone")?.toBoolean() == true
        isExamGraphicThreeDone = saveManager.loadData(fileName, "learningManager.isExamGraphicThreeDone")?.toBoolean() == true
        examGraphicOneMark = saveManager.loadData(fileName, "learningManager.examGraphicOneMark")?.toInt() ?: 0
        examGraphicTwoMark = saveManager.loadData(fileName, "learningManager.examGraphicTwoMark")?.toInt() ?: 0
        examGraphicThreeMark = saveManager.loadData(fileName, "learningManager.examGraphicThreeMark")?.toInt() ?: 0

        isExamProgrammingOneDone = saveManager.loadData(fileName, "learningManager.isExamProgrammingOneDone")?.toBoolean() == true
        isExamProgrammingTwoDone = saveManager.loadData(fileName, "learningManager.isExamProgrammingTwoDone")?.toBoolean() == true
        isExamProgrammingThreeDone = saveManager.loadData(fileName, "learningManager.isExamProgrammingThreeDone")?.toBoolean() == true
        examProgrammingOneMark = saveManager.loadData(fileName, "learningManager.examProgrammingOneMark")?.toInt() ?: 0
        examProgrammingTwoMark = saveManager.loadData(fileName, "learningManager.examProgrammingTwoMark")?.toInt() ?: 0
        examProgrammingThreeMark = saveManager.loadData(fileName, "learningManager.examProgrammingThreeMark")?.toInt() ?: 0

        isExamDesignOneDone = saveManager.loadData(fileName, "learningManager.isExamDesignOneDone")?.toBoolean() == true
        isExamDesignTwoDone = saveManager.loadData(fileName, "learningManager.isExamDesignTwoDone")?.toBoolean() == true
        isExamDesignThreeDone = saveManager.loadData(fileName, "learningManager.isExamDesignThreeDone")?.toBoolean() == true
        examDesignOneMark = saveManager.loadData(fileName, "learningManager.examDesignOneMark")?.toInt() ?: 0
        examDesignTwoMark = saveManager.loadData(fileName, "learningManager.examDesignTwoMark")?.toInt() ?: 0
        examDesignThreeMark = saveManager.loadData(fileName, "learningManager.examDesignThreeMark")?.toInt() ?: 0
    }
}
