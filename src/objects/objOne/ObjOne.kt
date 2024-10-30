package objects.objOne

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

    private var lastJumpTime: Long = 0

    override fun update() {
        if (inputManager.isPressed(KEY._SPACE) && physics.grounded && (System.currentTimeMillis() - lastJumpTime >= 500)) {
            physics.addForce(0.0, -800.0)
            lastJumpTime = System.currentTimeMillis()
        }
        if (inputManager.isPressed(KEY._D)) {
            physics.addForce(5.0, 0.0)
        }
        if (inputManager.isPressed(KEY._A)) {
            physics.addForce(-5.0, 0.0)
        }
    }
}