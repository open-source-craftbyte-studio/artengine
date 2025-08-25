package main.kotlin.com.dev.radziu.custom

import com.artengine.types.GameScene
import com.artengine.types.`object`.GameObject
import com.artengine.types.`object`.GameObjectType

class SpeechBubble (name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        type = GameObjectType.TEXT
        text = SpeechBubbleAbstract(this)
        text.zIndex = 200
    }
}