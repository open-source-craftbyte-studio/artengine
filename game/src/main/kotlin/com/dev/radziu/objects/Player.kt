package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import kotlin.math.abs

const val PLAYER_OBJECT = "player_object"

class Player(name: String, scene: GameScene) : GameObject(name, scene) {
    var freezeLoop = false
    private val force = 200.0
    private val velocityCap = 30f
    private val speedMultiple = 2
    private val speechBubble = assignedGameScene.createObject(
        "speechBubblePlayer",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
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
            3,
        )

        animation.addAnimation(
            "walk_r",
            "/objects/Player/animations/walk_r/walk_r",
            ".png",
            12,
            18,
        )

        animation.addAnimation(
            "walk_l",
            "/objects/Player/animations/walk_l/walk_l",
            ".png",
            12,
            18,
        )

        animation.addAnimation(
            "walk_b",
            "/objects/Player/animations/walk_b/walk_b",
            ".png",
            4,
            12,
        )

        animation.addAnimation(
            "walk_f",
            "/objects/Player/animations/walk_f/walk_f",
            ".png",
            4,
            12,
        )

        animation.playAnimation("idle")
    }

    override fun earlyUpdate() {
        if (abs(physics.velocityY) > abs(physics.velocityX)) {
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

        if (inputManager.onPress(KEY._M)) {
            try {
                playerEquipment.drinkMonster()
            } catch (_: Exception) {
                spawnSpeechBubble("I don't have Monsters anymore, bro! ")
            }
        }

        if (inputManager.onPress(KEY._L)) {
            try {
                playerStats.skillTree.levelUpEnergyCapacity()
            } catch (_: Exception) {
                spawnSpeechBubble("I don't have skill points anymore, bro! ")
            }
        }
    }

    private var speechThread: Thread? = null
    fun spawnSpeechBubble(bubbleText: String) {
        speechThread?.interrupt()

        speechBubble.text.text = bubbleText
        speechBubble.enable()

        speechThread = Thread {
            try {
                Thread.sleep(2000)
                speechBubble.disable()
            } catch (_: Exception) {}
        }.apply { start() }
    }

    private fun playMovement(animationName: String) {
        if (animation.currentPlayedAnimation?.name == animationName) return
        animation.clearAnimation()
        animation.playAnimation(animationName)
    }

    private fun speedAnimation() {
        if ((physics.velocityX < -30f || physics.velocityX > 30f) && inputManager.isPressed(KEY._SHIFT)) {
            animation.currentPlayedAnimation?.fpsRate =
                (animation.currentPlayedAnimation?.initialFpsRate ?: 0) * speedMultiple
        } else {
            animation.currentPlayedAnimation?.fpsRate = animation.currentPlayedAnimation?.initialFpsRate ?: 0
        }
    }
}