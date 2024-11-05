package main.kotlin.objects

import main.kotlin.lib.game
import main.kotlin.lib.managers.KEY
import main.kotlin.lib.managers.inputManager
import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.`object`.GameObject

class ObjectSix(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        onMouseLeave()
    }

    override fun onMouseOver() {
        if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
            game.exit()
        }
    }

    override fun onMouseEnter() {
        sprite.set(
            "/objects/objectSix/sprites/exit-hover.png",
            300,
            80,
            4,
        )
    }

    override fun onMouseLeave() {
        sprite.set(
            "/objects/objectSix/sprites/exit.png",
            300,
            80,
            4,
        )
    }
}