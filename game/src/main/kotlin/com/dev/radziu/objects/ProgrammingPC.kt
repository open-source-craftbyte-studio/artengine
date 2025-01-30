package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class ProgrammingPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    var debugged = false
    var developed = false

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleProgrammingPC",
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

        val mission6 = missionManager.getMission("6")
        if (playerStats.skillTree.programmingLvl >= 13) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !developed) {
                developed = true
                stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission6 != null && !mission6.done && !developed) {
                    speak(i18n.T("unique.pcp_create_ai"))
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        val mission5 = missionManager.getMission("5")
        if (playerStats.skillTree.programmingLvl >= 7) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !debugged) {
                debugged = true
                stopSpeak()
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission5 != null && !mission5.done && !debugged) {
                    speak(i18n.T("unique.pcp_debug"))
                }

                if (mission6 != null && !mission6.done && debugged) {
                    speak(i18n.T("unique.pcp_req_lvl_13"))
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive ) {
            if (mission5 != null && !mission5.done) {
                speak(i18n.T("unique.pcp_req_lvl_7"))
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
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.debugged", debugged.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.developed", developed.toString())
    }

    fun load(fileName: String, prefix: String) {
        debugged = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.debugged") == "true"
        developed = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.developed") == "true"
    }
}