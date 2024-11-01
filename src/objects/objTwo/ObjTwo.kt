package objects.objTwo

import lib.types.GameScene
import lib.types.`object`.GameObject

class ObjTwo(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            path("/sprites/wall.jpg"),
            300,
            30,
            0,
        )
    }
}