package objects.objectFour

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.GameScene
import lib.types.GameSound
import lib.types.`object`.GameObject

class ObjectFour(name: String, scene: GameScene): GameObject(name, scene) {
    private var walking = false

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

        if (inputManager.onPress(KEY._SPACE) && physics.grounded) {
            physics.addForce(0.0, -800.0)
        }
        if (inputManager.isPressed(KEY._D)) {
            physics.addForce(5.0, 0.0)
        }
        if (inputManager.isPressed(KEY._A)) {
            physics.addForce(-5.0, 0.0)
        }
    }
}