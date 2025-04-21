package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.SpeechBubble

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

    fun displayDefault(text: String, distance: Int = 200) {
        val now = System.currentTimeMillis()
        if (now - lastSpeakUpdate < 500) return
        lastSpeakUpdate = now

        if (player == null) {
            player = parent.assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        val dist = parent.getDistanceTo(player!!)

        if (dist <= distance) speak(text)
        else stopSpeak()
    }

    fun speak(content: String, force: Boolean = false) {
        if (isSpeechBubbleActive && !force) return
        speechBubble.text.text = content
        speechBubble.enable()
        isSpeechBubbleActive = true
    }

    fun stopSpeak(force: Boolean = false) {
        if (!isSpeechBubbleActive && !force) return
        speechBubble.disable()
        isSpeechBubbleActive = false
    }

}