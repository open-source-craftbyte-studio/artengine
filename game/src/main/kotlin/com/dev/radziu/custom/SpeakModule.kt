package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player

class SpeakModule(val parent: GameObject) {
    private var lastSpeakUpdate = System.currentTimeMillis()
    private var player: Player? = null

    var isSpeechBubbleActive = false
    val speechBubble = parent.assignedGameScene.createObject(
        "speechBubble",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    init {
        isSpeechBubbleActive = false
    }

    fun displayDefault(text: String, distance: Int = 200, offsetX: Double = 0.0, offsetY: Double = 0.0) {
        val now = System.currentTimeMillis()
        if (now - lastSpeakUpdate < 500) return
        lastSpeakUpdate = now

        if (player == null) {
            player = parent.assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (parent.getDistanceTo(player!!, offsetX, offsetY) <= distance) speak(text)
        else stopSpeak()
    }

    fun speak(content: String) {
        if (isSpeechBubbleActive) return
        speechBubble.text.text = content
        speechBubble.enable()
        isSpeechBubbleActive = true
    }

    fun stopSpeak() {
        if (!isSpeechBubbleActive) return
        speechBubble.disable()
        isSpeechBubbleActive = false
    }

}