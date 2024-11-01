package objects.objThree

import lib.types.GameScene
import lib.types.`object`.GameObject

class ObjThree(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            path("/sprites/box.png"),
            50,
            50,
            0,
        )
    }
}