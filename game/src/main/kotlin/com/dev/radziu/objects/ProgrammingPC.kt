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

class ProgrammingPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    var debugged = false
    var developed = false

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

        val mission6 = missionManager.getMission("6")
        if (playerStats.skillTree.programmingLvl >= 13) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !developed) {
                developed = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission6 != null && !mission6.done && !developed) {
                    speakModule.speak(i18n.T("unique.pcp_create_ai"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        val mission5 = missionManager.getMission("5")
        if (playerStats.skillTree.programmingLvl >= 7) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !debugged) {
                debugged = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission5 != null && !mission5.done && !debugged) {
                    speakModule.speak(i18n.T("unique.pcp_debug"))
                }

                if (mission6 != null && !mission6.done && debugged) {
                    speakModule.speak(i18n.T("unique.pcp_req_lvl_13"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive ) {
            if (mission5 != null && !mission5.done) {
                speakModule.speak(i18n.T("unique.pcp_req_lvl_7"))
            }
        } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            speakModule.stopSpeak()
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.debugged", debugged.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.developed", developed.toString())
    }

    fun load(fileName: String, prefix: String) {
        debugged = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.debugged") == "true"
        developed = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.developed") == "true"
    }
}