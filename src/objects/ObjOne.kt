package objects

import lib.deltaTime
import lib.types.GameObject
import lib.managers.inputManager
import lib.managers.KEY
import java.awt.Color

class ObjOne(
    name: String,
    x: Double,
    y: Double,
    width: Int,
    height: Int,
    color: Color = Color.RED
) : GameObject(name, x, y, width, height, color) {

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