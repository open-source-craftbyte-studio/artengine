package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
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
    val endButton = assignedGameScene.createObject("exit", MainMenuButton::class)

    private val buttonHeight = 60
    private val buttonWidth = 300

    init {
        sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        val allTexts = listOf(endText, endText1, endText2, endText3, endText4, endText5, endText6, endText7, endText8, endText9)

        allTexts.forEach {
            it.set("", HorizontalAlignment.CENTER, 450, 24)
            it.text.color = Color.BLACK
            it.disable()
        }

        endButton.disable()
        endButton.setData("Exit", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
                sceneMainMenu?.enable()
                sceneMainMenu?.mainCamera?.enable()

                assignedGameScene.disable()
            }
        }
    }

    override fun onEnable() {
        endButton.enable()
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
    }

    override fun onDisable() {
        endButton.disable()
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
    }

     fun updatePos() {
         val center = assignedGameScene.mainCamera.getCenterPoint()
         setAtCenterOfPoint(
             center.first,
             center.second,
         )

         endButton.setAtCenterOfPoint(
            center.first,
            center.second + 160,
        )

         val space = 30
         val startY = center.second - 180.0
         val texts = listOf(endText1, endText2, endText3, endText4, endText5, endText6, endText7, endText8, endText9, endText)

         texts.withIndex().forEach { (i, text) ->
             val y = startY + i * space
             text.setAtCenterOfPoint(center.first, y)
         }
     }
}