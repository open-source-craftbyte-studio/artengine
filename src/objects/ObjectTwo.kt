package objects

import lib.types.GameScene
import lib.types.`object`.GameObject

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