package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.saveManager

class Book(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var picked = false

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleCard",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    override fun onInit() {
        sprite.set(
            "/objects/book.png",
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

        if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) < 200) {
            playerEquipment.isBookPicked = true
            picked = true
            stopSpeak()
            disable()
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
            speak(i18n.T("unique.bookText"))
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
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.picked", picked.toString())
    }

    fun load(fileName: String, prefix: String) {
        var isPicked: Boolean = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.picked") == "true"
        picked = isPicked
        if (isPicked) {
            disable()
        }
    }
}