package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.*

class Rector(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleRector",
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
            "/objects/rector.png",
            45,
            109,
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

        if (!dialogManager.usedDialogs.contains(RECTOR_DIALOG_1)) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(RECTOR_DIALOG_1, arrayOf(this, player as Player))
            }
            return
        }

        val missionA = missionManager.getMission(mission17.id)
        val missionB = missionManager.getMission(mission18.id)
        val missionC = missionManager.getMission(mission19.id)

        if (
            !dialogManager.usedDialogs.contains(RECTOR_DIALOG_2)
            && missionA != null && missionA.done
            && missionB != null && missionB.done
            && missionC != null && missionC.done
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                speak(i18n.T("unique.rectorText"))
            }

            if (getDistanceTo(player!!) <= 200 && inputManager.onPress(KEY._F)) {
                stopSpeak()
                dialogManager.startDialog(RECTOR_DIALOG_2, arrayOf(this, player as Player))
            }
            return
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

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}