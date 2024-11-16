package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import main.kotlin.com.dev.radziu.custom.SpeechBubble

class TextBox (name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        type = GameObjectType.TEXT
        text = SpeechBubble(this)
        text.zIndex = 200
        text.text = "Hitler nie wiedział o holokauście!"
    }
}