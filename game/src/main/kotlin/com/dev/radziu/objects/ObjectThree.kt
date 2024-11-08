package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject

class ObjectThree(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        physics.enabled = true
        physics.static = false
        physics.bounciness = 0.0
        physics.mass = 0.4

        sprite.set(
            "/objects/objectThree/sprites/box.png",
            50,
            50,
            0,
        )
    }
}
