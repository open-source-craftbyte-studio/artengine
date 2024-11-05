package main.kotlin.objects

import main.kotlin.lib.managers.KEY
import main.kotlin.lib.managers.inputManager
import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.`object`.GameObject

class ObjectFour(name: String, scene: GameScene): GameObject(name, scene) {
    private var walking = false

    override fun onInit() {
        sprite.set(
            "/objects/objectFour/sprites/human.png",
            50,
            100,
            4,
        )

        animation.addAnimation(
            "walking",
            "/objects/objectFour/animations/walking/kaltka",
            ".png",
            54,
        )

        animation.addAnimation(
            "idle",
            "/objects/objectFour/animations/idle/idle",
            ".png",
            60,
        )

        animation.playAnimation("idle")
        animation.fpsRate =61
    }

    override fun update() {
        if (physics.velocityX > 30f || physics.velocityX < -30f) {
            if (!walking) {
                animation.clearAnimation()
                animation.playAnimation("walking")
                walking = true
            }
        } else {
            if (walking) {
                animation.clearAnimation()
                animation.playAnimation("idle")
                walking = false
            }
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