package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class DesignPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    var dialogCreated = false
    var gdoCreated = false

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleDesignPC",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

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
        speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }
        if (player!!.freezeLoop) return

        val mission6 = missionManager.getMission("9")
        if (playerStats.skillTree.gameDesignLvl >= 13) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !gdoCreated) {
                gdoCreated = true
                stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission6 != null && !mission6.done && !gdoCreated) {
                    speak(i18n.T("unique.pcd_create_gdo"))
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        val mission5 = missionManager.getMission("8")
        if (playerStats.skillTree.gameDesignLvl >= 7) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !dialogCreated) {
                dialogCreated = true
                stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission5 != null && !mission5.done && !dialogCreated) {
                    speak(i18n.T("unique.pcd_dialogs"))
                }

                if (mission6 != null && !mission6.done && dialogCreated) {
                    speak(i18n.T("unique.pcd_req_lvl_13"))
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive ) {
            if (mission5 != null && !mission5.done) {
                speak(i18n.T("unique.pcd_req_lvl_7"))
            }
        } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            stopSpeak()
        }
    }

    fun speak(content: String) {
        speechBubble.text.text = content
        speechBubble.enable()
        isSpeechBubbleActive = true
    }

    fun stopSpeak() {
        speechBubble.disable()
        isSpeechBubbleActive = false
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