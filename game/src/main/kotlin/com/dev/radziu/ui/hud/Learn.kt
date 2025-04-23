package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import main.kotlin.com.dev.radziu.utils.config

class Learn(name: String, scene: GameScene) : GameObject(name, scene) {
    val learnGraphic = assignedGameScene.createObject("learnGraphic", MainMenuButton::class)
    val learnProgramming = assignedGameScene.createObject("learnProgramming", MainMenuButton::class)
    val learnDesign = assignedGameScene.createObject("learnDesign", MainMenuButton::class)

    private val buttonHeight = 100
    private val buttonWidth = 600

    init {
        learnGraphic.disable()
        learnGraphic.setData("Graphic", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                handleLearning(1)
                disable()
            }
        }

        learnProgramming.disable()
        learnProgramming.setData("Programming", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                handleLearning(2)
                disable()
            }
        }

        learnDesign.disable()
        learnDesign.setData("Design", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                handleLearning(3)
                disable()
            }
        }
    }

    override fun onEnable() {
        learnProgramming.enable()
        learnGraphic.enable()
        learnDesign.enable()
    }

    override fun onDisable() {
        learnProgramming.disable()
        learnGraphic.disable()
        learnDesign.disable()
    }

     fun updatePos() {
         val center = assignedGameScene.mainCamera.getCenterPoint()
         setAtCenterOfPoint(
             center.first,
             center.second,
         )

         learnGraphic.setAtCenterOfPoint(center.first, center.second -150)
         learnProgramming.setAtCenterOfPoint(center.first, center.second)
         learnDesign.setAtCenterOfPoint(center.first, center.second + 150)
    }

    fun handleLearning(type: Int) {
        try {
            playerStats.useEnergy(35f)
            (assignedGameScene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.T("unique.learning")) {
                if (type == 1) {
                    learningManager.learGraphic()
                } else if (type == 2) {
                    learningManager.learProgramming()
                } else if (type == 3) {
                    learningManager.learDesign()
                }

                var hours = 2
                var minutes = 30

                var totalMinutes = (hours * 60) + minutes - playerStats.skillTree.learningLvl
                var newHours = totalMinutes / 60
                var newMinutes = totalMinutes % 60

                playerStats.addExp(config.learnExp)
                timeManager.skipTime(newHours, newMinutes)
            }
        } catch (_: Exception) {
            (assignedGameScene.getGameObject(PLAYER_OBJECT) as Player).spawnSpeechBubble(i18n.T("unique.tired"))
        }
    }
}