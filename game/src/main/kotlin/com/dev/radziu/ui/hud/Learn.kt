package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.mission11
import main.kotlin.com.dev.radziu.services.mission12
import main.kotlin.com.dev.radziu.services.mission13
import main.kotlin.com.dev.radziu.services.mission14
import main.kotlin.com.dev.radziu.services.mission15
import main.kotlin.com.dev.radziu.services.mission16
import main.kotlin.com.dev.radziu.services.mission17
import main.kotlin.com.dev.radziu.services.mission18
import main.kotlin.com.dev.radziu.services.mission19
import main.kotlin.com.dev.radziu.services.missionManager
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

        learnGraphic.setAtCenterOfPoint(center.first, center.second - 150)
        learnProgramming.setAtCenterOfPoint(center.first, center.second)
        learnDesign.setAtCenterOfPoint(center.first, center.second + 150)
    }

    fun handleLearning(type: Int) {
        val player = (assignedGameScene.getGameObject(PLAYER_OBJECT) as Player)

        if (playerStats.isHungry) {
            player.spawnSpeechBubble(i18n.t("unique.hungry"))
            return
        }

        if (config.energyToLearn > playerStats.energy) {
            player.spawnSpeechBubble(i18n.t("unique.tired"))
            return
        }

        when (type) {
            1 -> {
                val missions = listOf(
                    missionManager.getMission(mission11.id)?.done,
                    missionManager.getMission(mission14.id)?.done,
                    missionManager.getMission(mission17.id)?.done
                )
                val cap = calculateCap(missions)
                if (cap <= learningManager.learnedGraphics) {
                    player.spawnSpeechBubble(i18n.t("unique.finish_exam"))
                    return
                }
            }

            2 -> {
                val missions = listOf(
                    missionManager.getMission(mission12.id)?.done,
                    missionManager.getMission(mission15.id)?.done,
                    missionManager.getMission(mission18.id)?.done
                )
                val cap = calculateCap(missions)
                if (cap <= learningManager.learnedProgramming) {
                    player.spawnSpeechBubble(i18n.t("unique.finish_exam"))
                    return
                }
            }

            3 -> {
                val missions = listOf(
                    missionManager.getMission(mission13.id)?.done,
                    missionManager.getMission(mission16.id)?.done,
                    missionManager.getMission(mission19.id)?.done
                )
                val cap = calculateCap(missions)
                if (cap <= learningManager.learnedDesign) {
                    player.spawnSpeechBubble(i18n.t("unique.finish_exam"))
                    return
                }
            }

            else -> throw IllegalArgumentException("Unsupported learning type: $type")
        }

        (assignedGameScene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.t("unique.learning")) {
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

    private fun calculateCap(missions: List<Boolean?>): Int {
        val thresholds = config.minMaxExamThresholds
        val (e1, e2, e3) = thresholds.map { it.second }
        return when {
            missions[0] == false -> e1
            missions[0] == true && missions[1] == false -> e2
            missions[1] == true && missions[2] == false -> e3
            else -> e1
        }
    }
}