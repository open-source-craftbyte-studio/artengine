package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import kotlin.math.abs

class Player(name: String, scene: GameScene) : GameObject(name, scene) {
    var freezeLoop = false
    private val force = 200.0
    private val velocityCap = 30f
    private val speedMultiple = 2
    private val speechBubble = assignedGameScene.createObject(
        "speechBubblePlayer",
        TextBox::class,
        0.0,
        0.0,
        false,
    )
    private var isSpeechBubbleActive = false
    private var index = 0

    private var texts = arrayListOf<String>(
        "Hello World",
        "Long text coverage test. Lets check if its working correctly!",
        "No.",
        )

    override fun onInit() {
        physics.enabled = true
        physics.static = false
        physics.bounciness = 0.0
        physics.mass = 1.0
        physics.gravity = 0.0
        physics.friction = 0.3

        sprite.set(
            "/objects/Player/sprites/human.png",
            50,
            100,
            4,
        )

        animation.addAnimation(
            "idle",
            "/objects/Player/animations/idle/idle",
            ".png",
            6,
            3
        )

        animation.addAnimation(
            "walk_r",
            "/objects/Player/animations/walk_r/walk_r",
            ".png",
            12,
            18
        )

        animation.addAnimation(
            "walk_l",
            "/objects/Player/animations/walk_l/walk_l",
            ".png",
            12,
            18
        )

        animation.addAnimation(
            "walk_b",
            "/objects/Player/animations/walk_b/walk_b",
            ".png",
            4,
            12
        )

        animation.addAnimation(
            "walk_f",
            "/objects/Player/animations/walk_f/walk_f",
            ".png",
            4,
            12
        )

        animation.playAnimation("idle")
    }

    override fun earlyUpdate() {
        if (abs(physics.velocityY) >  abs(physics.velocityX)) {
            if (physics.velocityY < -velocityCap) {
                playMovement("walk_b")
            } else if (physics.velocityY > velocityCap) {
                playMovement("walk_f")
            } else {
                playMovement("idle")
            }
        } else {
            if (physics.velocityX < -velocityCap) {
                playMovement("walk_l")
            } else if (physics.velocityX > velocityCap) {
                playMovement("walk_r")
            } else {
                playMovement("idle")
            }
        }

        speedAnimation()
        speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (freezeLoop) return

        var calcForce = force
        if (inputManager.isPressed(KEY._SHIFT)) {
            calcForce *= speedMultiple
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

        if (inputManager.onPress(KEY._SPACE)) {
            isSpeechBubbleActive = !isSpeechBubbleActive
            if (isSpeechBubbleActive) {
                try {
                    speechBubble.text.text = texts[index]
                } catch (_: Exception) {
                    index = 0
                    speechBubble.text.text = texts[index]
                }

                speechBubble.enable()
            } else {
                speechBubble.disable()
                index += 1
            }
        }
    }

    private fun playMovement(animationName: String) {
        if (animation.currentPlayedAnimation?.name == animationName ) return
        animation.clearAnimation()
        animation.playAnimation(animationName)
    }

    private fun speedAnimation() {
        if ((physics.velocityX < -30f || physics.velocityX > 30f) && inputManager.isPressed(KEY._SHIFT)) {
            animation.currentPlayedAnimation?.fpsRate = (animation.currentPlayedAnimation?.initialFpsRate ?: 0) * speedMultiple
        } else {
            animation.currentPlayedAnimation?.fpsRate = animation.currentPlayedAnimation?.initialFpsRate ?: 0
        }
    }
}