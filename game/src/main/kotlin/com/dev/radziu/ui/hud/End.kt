package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.utils.config
import java.awt.Color

class End(name: String, scene: GameScene) : GameObject(name, scene) {
    val endText = assignedGameScene.createObject("endText", TextHUD::class)
    val endText1 = assignedGameScene.createObject("endText1", TextHUD::class)
    val endText2 = assignedGameScene.createObject("endText2", TextHUD::class)
    val endText3 = assignedGameScene.createObject("endText3", TextHUD::class)
    val endText4 = assignedGameScene.createObject("endText4", TextHUD::class)
    val endText5 = assignedGameScene.createObject("endText5", TextHUD::class)
    val endText6 = assignedGameScene.createObject("endText6", TextHUD::class)
    val endText7 = assignedGameScene.createObject("endText7", TextHUD::class)
    val endText8 = assignedGameScene.createObject("endText7", TextHUD::class)
    val endText9 = assignedGameScene.createObject("endText7", TextHUD::class)

    private val entryText = assignedGameScene.createObject("entryText", TextHUD::class)
    private val dayText = assignedGameScene.createObject("dayText", TextHUD::class)
    private val exitText = assignedGameScene.createObject("exitText", TextHUD::class)

    init {
        sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        val allTexts =
            listOf(endText, endText1, endText2, endText3, endText4, endText5, endText6, endText7, endText8, endText9)

        allTexts.forEach {
            it.set("", HorizontalAlignment.CENTER, 450, 24)
            it.text.color = Color.WHITE
            it.disable()
        }

        entryText.set(i18n.t("unique.congratulation"), HorizontalAlignment.CENTER, 500, 34)
        entryText.enable()

        dayText.set("", HorizontalAlignment.CENTER, 500, 25)
        dayText.disable()

        exitText.set(i18n.t("unique.finish"), HorizontalAlignment.CENTER, 500, 25)
        exitText.disable()
    }

    override fun onEnable() {
        exitText.enable()
        endText.enable()
        endText1.enable()
        endText2.enable()
        endText3.enable()
        endText4.enable()
        endText5.enable()
        endText6.enable()
        endText7.enable()
        endText8.enable()
        endText9.enable()
        entryText.enable()
        dayText.enable()
    }

    override fun onDisable() {
        exitText.disable()
        endText.disable()
        endText1.disable()
        endText2.disable()
        endText3.disable()
        endText4.disable()
        endText5.disable()
        endText6.disable()
        endText7.disable()
        endText8.disable()
        endText9.disable()
        entryText.disable()
        dayText.disable()
    }

    override fun update() {
        endText1.textUpdate("${i18n.t("unique.graphic_grade")} 1: " + learningManager.getExamResult("graphic1").second)
        endText2.textUpdate("${i18n.t("unique.graphic_grade")} 2: " + learningManager.getExamResult("graphic2").second)
        endText3.textUpdate("${i18n.t("unique.graphic_grade")} 3: " + learningManager.getExamResult("graphic3").second)
        endText4.textUpdate("${i18n.t("unique.programming_grade")} 1: " + learningManager.getExamResult("programming1").second)
        endText5.textUpdate("${i18n.t("unique.programming_grade")} 2: " + learningManager.getExamResult("programming2").second)
        endText6.textUpdate("${i18n.t("unique.programming_grade")} 3: " + learningManager.getExamResult("programming3").second)
        endText7.textUpdate("${i18n.t("unique.design_grades")} 1: " + learningManager.getExamResult("design1").second)
        endText8.textUpdate("${i18n.t("unique.design_grades")} 2: " + learningManager.getExamResult("design2").second)
        endText9.textUpdate("${i18n.t("unique.design_grades")} 3: " + learningManager.getExamResult("design3").second)
        endText.textUpdate("${i18n.t("unique.score_grade")}: " + learningManager.getAverageMark())

        dayText.textUpdate(
            "${i18n.t("unique.days_first")} ${
                timeManager.calculateDaysSince(
                    config.initYear,
                    config.initMonth,
                    config.initDay,
                    timeManager.year,
                    timeManager.month,
                    timeManager.day,
                )
            } ${i18n.t("unique.days_second")}"
        )

        if (inputManager.onPress(input.escape)) {
            assignedGameScene.disable()
            assignedGameScene.mainCamera.disable()

            Thread {
                val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
                sceneMainMenu?.enable()
                sceneMainMenu?.mainCamera?.enable()
                gameManager.currentScene = MAIN_MENU_SCENE
            }.start()
        }
    }

    fun updatePos() {
        val center = assignedGameScene.mainCamera.getCenterPoint()
        setAtCenterOfPoint(center.first, center.second)

        val space = 30
        val startY = center.second - 170.0

        entryText.setAtCenterOfPoint(center.first, startY - 20)
        dayText.setAtCenterOfPoint(center.first, startY + 40 - space)

        val texts =
            listOf(endText1, endText2, endText3, endText4, endText5, endText6, endText7, endText8, endText9, endText)
        texts.withIndex().forEach { (i, text) ->
            val y = startY + 40 + i * space
            text.setAtCenterOfPoint(center.first, y)
        }

        exitText.setAtCenterOfPoint(
            center.first,
            center.second + 200,
        )
    }
}