package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton

class End(name: String, scene: GameScene) : GameObject(name, scene) {
    val endText = assignedGameScene.createObject("endText", TextHUD::class)
    val endButton = assignedGameScene.createObject("exit", MainMenuButton::class)

    private val buttonHeight = 50
    private val buttonWidth = 200

    init {
        sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        endText.set("" + learningManager.getAverageMark(), HorizontalAlignment.CENTER, 450, 24)
        endText.text.overflowStyle = TextOverflowStyle.WRAP
        endText.disable()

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
    }

    override fun onDisable() {
        endButton.disable()
        endText.disable()
    }

    override fun update() {
        // TODO i18n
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
            center.second + 100,
        )

         endText.setAtCenterOfPoint(
             center.first,
             center.second,
         )
    }
}