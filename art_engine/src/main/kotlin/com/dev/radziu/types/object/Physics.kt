package com.dev.radziu.types.`object`

import com.dev.radziu.game
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.math.pow

@Suppress("unused")
class Physics(private val parent: GameObject) {
    var grounded: Boolean = false
    private val collideStartTimes: MutableMap<GameObject, Long> = mutableMapOf()
    private val previousCollisions = mutableSetOf<GameObject>()

    var enabled: Boolean = false
    var static: Boolean = false

    var velocityX: Double = 0.0
    var velocityY: Double = 0.0
    var friction: Double = 0.99
    var mass: Double = 0.2
    var bounciness: Double = 0.0
    var gravity: Double = 9.8

    fun updatePhysics() {
        if (!enabled || static) return

        velocityY += gravity * mass * game.deltaTime

        val effectiveFriction = friction.pow(game.deltaTime)
        velocityX *= effectiveFriction
        velocityY *= effectiveFriction

        parent.x += velocityX * game.deltaTime
        parent.y += velocityY * game.deltaTime
    }

    fun addForce(forceX: Double, forceY: Double) {
        velocityX += (forceX / mass) * game.deltaTime
        velocityY += (forceY / mass) * game.deltaTime
    }

    private fun isColliding(other: GameObject): Boolean {
        return parent.x < other.x + other.width &&
                parent.x + parent.width > other.x &&
                parent.y < other.y + other.height &&
                parent.y + parent.height > other.y
    }

    fun updateCollisions(gameObjects: ConcurrentLinkedQueue<GameObject>) {
        val currentCollisions = mutableSetOf<GameObject>()
        var foundGroundCollision = false

        for (other in gameObjects) {
            if (other != parent && isColliding(other)) {
                if (parent.y + parent.height <= other.y + 0.5f) {
                    foundGroundCollision = true
                }

                if (!previousCollisions.contains(other)) {
                    parent.onEnterCollision(other)
                    collideStartTimes[other] = System.currentTimeMillis()
                }

                if (enabled  && !static && other.physics.enabled) resolveCollision(other)
                parent.onCollision(other)
                currentCollisions.add(other)
            }
        }

        grounded = foundGroundCollision

        for (previous in previousCollisions) {
            if (!currentCollisions.contains(previous)) {
                parent.onLeaveCollision(previous)
                collideStartTimes.remove(previous)
            }
        }

        previousCollisions.clear()
        previousCollisions.addAll(currentCollisions)
    }


    fun collisionDurationWith(other: GameObject): Double {
        return collideStartTimes[other]?.let {
            (System.currentTimeMillis() - it) / 1000.0
        } ?: 0.0
    }

    private fun resolveCollision(other: GameObject) {
        val overlapRight = (parent.x + parent.width) - other.x
        val overlapLeft = other.x + other.width - parent.x
        val overlapBottom = (parent.y + parent.height) - other.y
        val overlapTop = other.y + other.height - parent.y

        val sticking = collisionDurationWith(other) > 0.2f

        if (minOf(overlapRight, overlapLeft) < minOf(overlapTop, overlapBottom)) {
            if ((overlapRight < overlapLeft && velocityX > 0) || (overlapLeft < overlapRight && velocityX < 0)) {
                if (overlapRight < overlapLeft) {
                    parent.x = other.x - parent.width
                } else {
                    parent.x = other.x + other.width
                }

                if (sticking) {
                    velocityX = 0.0
                    return
                }

                if (other.physics.static) {
                    velocityX = -velocityX * other.physics.bounciness
                } else {
                    val newVelocityX1 =  (velocityX * (mass - other.physics.mass) + 2 * other.physics.mass * other.physics.velocityX) / (mass + other.physics.mass)
                    val newVelocityX2 =  (other.physics.velocityX * (other.physics.mass - mass) + 2 * mass * velocityX) / (mass + other.physics.mass)

                    velocityX = newVelocityX1
                    other.physics.velocityX = newVelocityX2
                }
            }
        } else {
            if ((overlapBottom < overlapTop && velocityY > 0) || (overlapTop < overlapBottom && velocityY < 0)) {
                if (overlapBottom < overlapTop) {
                    parent.y = other.y - parent.height
                } else {
                    parent.y = other.y + other.height
                }

                if (sticking) {
                    velocityY = 0.0
                    return
                }

                if (other.physics.static) {
                    velocityY = -velocityY * other.physics.bounciness
                } else {
                    val newVelocityY1 = (velocityY * (mass - other.physics.mass) + 2 * other.physics.mass * other.physics.velocityY) / (mass + other.physics.mass)
                    val newVelocityY2 = (other.physics.velocityY * (other.physics.mass - mass) + 2 * mass * velocityY) / (mass + other.physics.mass)

                    velocityY = -newVelocityY1
                    other.physics.velocityY = newVelocityY2
                }
            }
        }
    }
}

