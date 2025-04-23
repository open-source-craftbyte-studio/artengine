package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType

class SpeechBubble (name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        type = GameObjectType.TEXT
        text = SpeechBubbleAbstract(this)
        text.zIndex = 200
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}