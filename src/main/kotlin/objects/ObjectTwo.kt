package main.kotlin.objects

import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.`object`.GameObject

class ObjectTwo(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            "/objects/objectTwo/sprites/wall.jpg",
            300,
            30,
            0,
        )
    }
}