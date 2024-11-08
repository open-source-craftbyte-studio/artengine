package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.game
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject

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