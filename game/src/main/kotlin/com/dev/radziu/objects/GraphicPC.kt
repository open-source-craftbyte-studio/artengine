package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class GraphicPC(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    private var rigged = false
    private var shaded = false

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleGraphicPC",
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

        var mission3 = missionManager.getMission("3")
        if (playerStats.skillTree.graphicsLvl >= 13) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !shaded) {
                shaded = true
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission3 != null && !mission3.done && !shaded) {
                    speak(i18n.T("unique.pc_create_shaders"))
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        var mission2 = missionManager.getMission("2")
        if (playerStats.skillTree.graphicsLvl >= 7) {
            if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200 && !rigged) {
                rigged = true
            }

            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                if (mission2 != null && !mission2.done && !rigged) {
                    speak(i18n.T("unique.armorText")) // TODO create riggs
                }

                if (mission3 != null && !mission3.done && rigged) {
                    speak(i18n.T("unique.armorText")) // TODO reach lvl 13
                }
            } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
                stopSpeak()
            }
            return
        }

        var mission1 = missionManager.getMission("1")
        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive ) {
            if (mission1 != null && !mission1.done) {
                speak(i18n.T("unique.armorText")) // TODO create riggs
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
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.rigged", rigged.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.shaded", shaded.toString())
    }

    fun load(fileName: String, prefix: String) {
        rigged = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.rigged") == "true"
        shaded = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.shaded") == "true"
    }
}