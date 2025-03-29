package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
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

        endText.set("", HorizontalAlignment.CENTER, 450, 24)
        endText.text.color = Color.BLACK
        endText.disable()

        endText1.set("", HorizontalAlignment.CENTER, 450, 24)
        endText1.text.color = Color.BLACK
        endText1.disable()

        endText2.set("", HorizontalAlignment.CENTER, 450, 24)
        endText2.text.color = Color.BLACK
        endText2.disable()

        endText3.set("", HorizontalAlignment.CENTER, 450, 24)
        endText3.text.color = Color.BLACK
        endText3.disable()

        endText4.set("", HorizontalAlignment.CENTER, 450, 24)
        endText4.text.color = Color.BLACK
        endText4.disable()

        endText5.set("", HorizontalAlignment.CENTER, 450, 24)
        endText5.text.color = Color.BLACK
        endText5.disable()

        endText6.set("", HorizontalAlignment.CENTER, 450, 24)
        endText6.text.color = Color.BLACK
        endText6.disable()

        endText7.set("", HorizontalAlignment.CENTER, 450, 24)
        endText7.text.color = Color.BLACK
        endText7.disable()

        endText8.set("", HorizontalAlignment.CENTER, 450, 24)
        endText8.text.color = Color.BLACK
        endText8.disable()

        endText9.set("", HorizontalAlignment.CENTER, 450, 24)
        endText9.text.color = Color.BLACK
        endText9.disable()

        endButton.disable()
        endButton.setData("Exit", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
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
        // TODO i18n
        endText1.textUpdate("Graphic grade 1: " + learningManager.getExamResult("graphic1").second)
        endText2.textUpdate("Graphic grade 2: " + learningManager.getExamResult("graphic2").second)
        endText3.textUpdate("Graphic grade 3: " + learningManager.getExamResult("graphic3").second)
        endText4.textUpdate("Programming grade 1: " + learningManager.getExamResult("programming1").second)
        endText5.textUpdate("Programming grade 2: " + learningManager.getExamResult("programming2").second)
        endText6.textUpdate("Programming grade 3: " + learningManager.getExamResult("programming3").second)
        endText7.textUpdate("Design grade 1: " + learningManager.getExamResult("design1").second)
        endText8.textUpdate("Design grade 2: " + learningManager.getExamResult("design2").second)
        endText9.textUpdate("Design grade 3: " + learningManager.getExamResult("design3").second)
        endText.textUpdate("You're score is: " + learningManager.getAverageMark())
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

         var yval = center.second - 180.0
         val space = 30
         endText1.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText2.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText3.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText4.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText5.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText6.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText7.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText8.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText9.setAtCenterOfPoint(center.first, yval)
         yval += space
         endText.setAtCenterOfPoint(center.first, yval)
     }
}