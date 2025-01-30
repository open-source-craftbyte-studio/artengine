package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.*
import main.kotlin.com.dev.radziu.ui.HUD.HUD

class Alex(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var pc: DesignPC? = null

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleAlex",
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
            "/objects/Alex/sprites/sprite.png",
            60,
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

        if (pc == null) {
            pc = assignedGameScene.getGameObject("DesignPC") as DesignPC
            return
        }

        if (assignedGameScene.getGameObject("HUD") == null) return
        val hud = assignedGameScene.getGameObject("HUD") as HUD

        if (player!!.freezeLoop) return

        if (!dialogManager.usedDialogs.contains(ALEX_DIALOG_1)) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                hud.closeAll()
                dialogManager.startDialog(ALEX_DIALOG_1, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(ALEX_DIALOG_1) &&
            !dialogManager.usedDialogs.contains(ALEX_DIALOG_2) &&
            playerEquipment.isDesignBoardPicked
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                hud.closeAll()
                dialogManager.startDialog(ALEX_DIALOG_2, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(ALEX_DIALOG_1) &&
            dialogManager.usedDialogs.contains(ALEX_DIALOG_2) &&
            !dialogManager.usedDialogs.contains(ALEX_DIALOG_3) &&
            pc!!.dialogCreated
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                hud.closeAll()
                dialogManager.startDialog(ALEX_DIALOG_3, arrayOf(this, player as Player))
            }
            return
        }

        if (
            dialogManager.usedDialogs.contains(ALEX_DIALOG_1) &&
            dialogManager.usedDialogs.contains(ALEX_DIALOG_2) &&
            dialogManager.usedDialogs.contains(ALEX_DIALOG_3) &&
            !dialogManager.usedDialogs.contains(ALEX_DIALOG_4) &&
            pc!!.gdoCreated
        ) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                hud.closeAll()
                dialogManager.startDialog(ALEX_DIALOG_4, arrayOf(this, player as Player))
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
            speak(i18n.T("unique.alexText"))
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
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}