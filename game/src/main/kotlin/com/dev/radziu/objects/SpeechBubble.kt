package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import main.kotlin.com.dev.radziu.custom.SpeechBubbleAbstract
import main.kotlin.com.dev.radziu.services.saveManager

class SpeechBubble (name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        type = GameObjectType.TEXT
        text = SpeechBubbleAbstract(this)
        text.zIndex = 200
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}