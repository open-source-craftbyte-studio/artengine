package com.dev.radziu.objects

import com.dev.radziu.lib.game
import com.dev.radziu.lib.managers.KEY
import com.dev.radziu.lib.managers.inputManager
import com.dev.radziu.lib.types.GameScene
import com.dev.radziu.lib.types.`object`.GameObject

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