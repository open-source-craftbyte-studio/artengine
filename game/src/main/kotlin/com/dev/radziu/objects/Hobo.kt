package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.*

class Hobo(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleHobo",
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
            "/objects/hobo.png",
            62,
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

        if (!dialogManager.usedDialogs.contains(HOBO_DIALOG_1)) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(HOBO_DIALOG_1, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(HOBO_DIALOG_1) &&
            !dialogManager.usedDialogs.contains(HOBO_DIALOG_2) &&
            false
            //  first if programiing is asked and buyed from żabka employeee
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(HOBO_DIALOG_2, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(HOBO_DIALOG_1) &&
            dialogManager.usedDialogs.contains(HOBO_DIALOG_2) &&
            !dialogManager.usedDialogs.contains(HOBO_DIALOG_3) &&
            false
            // find capsel
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(HOBO_DIALOG_3, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(HOBO_DIALOG_1) &&
            dialogManager.usedDialogs.contains(HOBO_DIALOG_2) &&
            dialogManager.usedDialogs.contains(HOBO_DIALOG_3) &&
            !dialogManager.usedDialogs.contains(HOBO_DIALOG_4) &&
            false
            // ask about secret code żabka man
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(HOBO_DIALOG_4, arrayOf(this, player as Player))
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
            speak(i18n.T("unique.hoboText"))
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

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}