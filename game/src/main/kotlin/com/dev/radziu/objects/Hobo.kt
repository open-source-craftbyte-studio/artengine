package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.*

class Hobo(name: String, scene: GameScene) : GameObject(name, scene) {
    private var speakModule = SpeakModule(this)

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
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        speakModule.displayDefault(i18n.T("unique.hoboText"))
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}