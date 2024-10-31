package objects.objectFour

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.`object`.GameObject

class ObjectFour(name: String): GameObject(name) {
    override fun onInit() {
        sprite.set(
            path("/sprites/human.png"),
            50,
            100,
            4,
        )

        animation.addAnimation(
            "walking",
            path("/animations/walking/kaltka"),
            ".png",
            54,
        )
        animation.fpsRate = 100
    }

    private var lastJumpTime: Long = 0
    private var walking = false

    override fun update() {
            if (physics.velocityX > 30f || physics.velocityX < -30f) {
                if (!walking) {
                    animation?.playAnimation("walking")
                    walking = true
                }
            } else {
                animation?.clearAnimation()
                walking = false
            }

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