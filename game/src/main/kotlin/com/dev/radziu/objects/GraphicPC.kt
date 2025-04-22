package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class GraphicPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    var rigged = false
    var shaded = false

    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/pc.png",
            100,
            100,
            4,
        )
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }
        if (controlManager.isBusy(assignedGameScene)) return

        val mission3 = missionManager.getMission("3")
        if (playerStats.skillTree.graphicsLvl >= 13) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !shaded) {
                shaded = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission3 != null && mission3.done && !shaded) {
                    speakModule.speak(i18n.T("unique.pc_create_shaders"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        val mission2 = missionManager.getMission("2")
        if (playerStats.skillTree.graphicsLvl >= 7) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !rigged) {
                rigged = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission2 != null && mission2.done && !rigged) {
                    speakModule.speak(i18n.T("unique.pc_create_riggs"))
                }

                if (mission3 != null && mission3.done && rigged) {
                    speakModule.speak(i18n.T("unique.pc_req_lvl_13"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive ) {
            if (mission2 != null && !mission2.done) {
                speakModule.speak(i18n.T("unique.pc_req_lvl_7"))
            }
        } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            speakModule.stopSpeak()
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.rigged", rigged.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.shaded", shaded.toString())
    }

    fun load(fileName: String, prefix: String) {
        rigged = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.rigged") == "true"
        shaded = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.shaded") == "true"
    }
}