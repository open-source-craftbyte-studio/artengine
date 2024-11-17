package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import main.kotlin.com.dev.radziu.custom.SpeechBubbleAbstract

class SpeechBubble (name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        type = GameObjectType.TEXT
        text = SpeechBubbleAbstract(this)
        text.zIndex = 200
    }
}