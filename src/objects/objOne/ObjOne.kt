package objects.objOne

import lib.deltaTime
import lib.types.GameObject
import lib.managers.inputManager
import lib.managers.KEY

class ObjOne(name: String) : GameObject(name) {
    override fun onInit() {
        setSprite(
            path("/sprites/death.png"),
            80,
            80,
            1,
        )
    }

    override fun update() {
        var movement = 100.0
        movement = (movement * deltaTime)

        if (inputManager.isPressed(KEY._SHIFT)) {
            movement *= 2
        }

        if (inputManager.isPressed(KEY._W)) {
            y -= movement
        }
        if (inputManager.isPressed(KEY._S)) {
            y += movement
        }
        if (inputManager.isPressed(KEY._D)) {
            x += movement
        }
        if (inputManager.isPressed(KEY._A)) {
            x -= movement
        }
    }
}