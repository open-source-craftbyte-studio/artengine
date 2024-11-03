package objects

import lib.types.GameScene
import lib.types.`object`.GameObject

class ObjectThree(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            "/objects/objectThree/sprites/box.png",
            50,
            50,
            0,
        )
    }
}
