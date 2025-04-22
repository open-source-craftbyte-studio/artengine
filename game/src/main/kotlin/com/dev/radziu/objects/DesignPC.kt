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

class DesignPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    var dialogCreated = false
    var gdoCreated = false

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

        val mission9 = missionManager.getMission("9")
        if (playerStats.skillTree.gameDesignLvl >= 13) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !gdoCreated) {
                gdoCreated = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission9 != null && !mission9.done && !gdoCreated) {
                    speakModule.speak(i18n.T("unique.pcd_create_gdo"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        val mission8 = missionManager.getMission("8")
        if (playerStats.skillTree.gameDesignLvl >= 7) {
            if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200 && !dialogCreated) {
                dialogCreated = true
                speakModule.stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                if (mission8 != null && !mission8.done && !dialogCreated) {
                    speakModule.speak(i18n.T("unique.pcd_dialogs"))
                }

                if (mission9 != null && !mission9.done && dialogCreated) {
                    speakModule.speak(i18n.T("unique.pcd_req_lvl_13"))
                }
            } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                speakModule.stopSpeak()
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive ) {
            if (mission8 != null && !mission8.done) {
                speakModule.speak(i18n.T("unique.pcd_req_lvl_7"))
            }
        } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            speakModule.stopSpeak()
        }
    }


    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.dialogCreated", dialogCreated.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.gdoCreated", gdoCreated.toString())
    }

    fun load(fileName: String, prefix: String) {
        dialogCreated = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.dialogCreated") == "true"
        gdoCreated = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.gdoCreated") == "true"
    }
}