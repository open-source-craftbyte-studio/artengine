package main.kotlin.objects

import main.kotlin.lib.managers.KEY
import main.kotlin.lib.managers.inputManager
import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.`object`.GameObject

class ObjectFour(name: String, scene: GameScene) : GameObject(name, scene) {
    private var force = 200.0


    override fun onInit() {
        physics.enabled = true
        physics.static = false
        physics.bounciness = 0.0
        physics.mass = 1.0
        physics.gravity = 0.0
        physics.friction = 0.3

        sprite.set(
            "/objects/objectFour/sprites/human.png",
            50,
            100,
            4,
        )

        animation.addAnimation(
            "idle",
            "/objects/objectFour/animations/idle/idle",
            ".png",
            6,
            3
        )

        animation.addAnimation(
            "walk_r",
            "/objects/objectFour/animations/walk_r/walk_r",
            ".png",
            12,
            12
        )

        animation.addAnimation(
            "walk_l",
            "/objects/objectFour/animations/walk_l/walk_l",
            ".png",
            12,
            12
        )

        animation.playAnimation("idle")
    }

    override fun earlyUpdate() {
        if (physics.velocityX < -30f) {
            playMovement("walk_l")
        } else if (physics.velocityX > 30f) {
            playMovement("walk_r")
        } else {
            playMovement("idle")
        }

        speedAnimation()
    }

    override fun update() {
        var calcForce = force
        if (inputManager.isPressed(KEY._SHIFT)) {
            calcForce *= 2
        }

        if (inputManager.isPressed(KEY._W)) {
            physics.addForce(0.0, -calcForce)
        }
        if (inputManager.isPressed(KEY._S)) {
            physics.addForce(0.0, calcForce)
        }
        if (inputManager.isPressed(KEY._D)) {
            physics.addForce(calcForce, 0.0)
        }
        if (inputManager.isPressed(KEY._A)) {
            physics.addForce(-calcForce, 0.0)
        }
    }

    private fun playMovement(animationName: String) {
        if (animation.currentPlayedAnimation?.name == animationName ) return
        animation.clearAnimation()
        animation.playAnimation(animationName)
    }

    private fun speedAnimation() {
        if ((physics.velocityX < -30f || physics.velocityX > 30f) && inputManager.isPressed(KEY._SHIFT)) {
            animation.currentPlayedAnimation?.fpsRate = (animation.currentPlayedAnimation?.initialFpsRate ?: 0) * 2
        } else {
            animation.currentPlayedAnimation?.fpsRate = animation.currentPlayedAnimation?.initialFpsRate ?: 0
        }
    }
}