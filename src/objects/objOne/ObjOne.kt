package objects.objOne

import lib.deltaTime
import lib.types.`object`.GameObject
import lib.managers.inputManager
import lib.managers.KEY

class ObjOne(name: String) : GameObject(name) {
    override fun onInit() {
        sprite.set(
            path("/sprites/death.png"),
            80,
            80,
            1,
        )
    }

    override fun update() {
        if (inputManager.isPressed(KEY._W)) {
            physics.addForce(0.0, -1.0)
        }
        if (inputManager.isPressed(KEY._S)) {
            physics.addForce(0.0, 1.0)
        }
        if (inputManager.isPressed(KEY._D)) {
            physics.addForce(1.0, 0.0)
        }
        if (inputManager.isPressed(KEY._A)) {
            physics.addForce(- 1.0, 0.0)
        }
    }
}