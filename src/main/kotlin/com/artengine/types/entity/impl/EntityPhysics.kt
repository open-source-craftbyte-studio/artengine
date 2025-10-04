package com.artengine.types.entity.impl

import com.artengine.Engine
import com.artengine.types.entity.IEntityPhysics
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.math.pow

@Suppress("unused")
class EntityPhysics(
    private val engine: Engine,
    private val parent: Entity
): IEntityPhysics {
    var grounded: Boolean = false
    private val collideStartTimes: MutableMap<Entity, Long> = mutableMapOf()
    private val reusableCollisionList = mutableListOf<Entity>()
    private val previousCollisionsList = mutableListOf<Entity>()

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

        velocityY += gravity * mass * engine.getDeltaTime()

        val effectiveFriction = friction.pow(engine.getDeltaTime())
        velocityX *= effectiveFriction
        velocityY *= effectiveFriction

        parent.x += velocityX * engine.getDeltaTime()
        parent.y += velocityY * engine.getDeltaTime()
    }

    fun addForce(forceX: Double, forceY: Double) {
        velocityX += (forceX / mass) * engine.getDeltaTime()
        velocityY += (forceY / mass) * engine.getDeltaTime()
    }

    private fun isColliding(other: Entity): Boolean {
        return parent.x < other.x + other.width &&
                parent.x + parent.width > other.x &&
                parent.y < other.y + other.height &&
                parent.y + parent.height > other.y
    }

    fun updateCollisions(entities: ConcurrentLinkedQueue<Entity>) {
        val currentCollisions = reusableCollisionList
        currentCollisions.clear()

        var foundGroundCollision = false

        val iterator = entities.iterator()
        while (iterator.hasNext()) {
            val other = iterator.next()
            if (other !== parent && isColliding(other)) {
                if (parent.y + parent.height <= other.y + 0.5f) {
                    foundGroundCollision = true
                }

                var wasAlreadyColliding = false
                val prevSize = previousCollisionsList.size
                for (j in 0 until prevSize) {
                    if (previousCollisionsList[j] === other) {
                        wasAlreadyColliding = true
                        break
                    }
                }

                if (!wasAlreadyColliding) {
                    parent.onEnterCollision(other)
                    collideStartTimes[other] = System.currentTimeMillis()
                }

                if (enabled && !static && other.entityPhysics.enabled) resolveCollision(other)
                parent.onCollision(other)

                var alreadyInCurrent = false
                val currSize = currentCollisions.size
                for (j in 0 until currSize) {
                    if (currentCollisions[j] === other) {
                        alreadyInCurrent = true
                        break
                    }
                }
                if (!alreadyInCurrent) currentCollisions.add(other)
            }
        }

        grounded = foundGroundCollision

        val prevSize = previousCollisionsList.size
        val currSize = currentCollisions.size

        for (i in 0 until prevSize) {
            val previous = previousCollisionsList[i]

            var stillPresent = false
            for (j in 0 until currSize) {
                if (currentCollisions[j] === previous) {
                    stillPresent = true
                    break
                }
            }

            if (!stillPresent) {
                parent.onLeaveCollision(previous)
                collideStartTimes.remove(previous)
            }
        }

        if (previousCollisionsList.size >= currSize) {
            for (i in 0 until currSize) {
                previousCollisionsList[i] = currentCollisions[i]
            }
            previousCollisionsList.subList(currSize, previousCollisionsList.size).clear()
        } else {
            for (i in previousCollisionsList.indices) {
                previousCollisionsList[i] = currentCollisions[i]
            }
            for (i in previousCollisionsList.size until currSize) {
                previousCollisionsList.add(currentCollisions[i])
            }
        }
    }

    fun collisionDurationWith(other: Entity): Double {
        return collideStartTimes[other]?.let {
            (System.currentTimeMillis() - it) / 1000.0
        } ?: 0.0
    }

    private fun resolveCollision(other: Entity) {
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

                if (other.entityPhysics.static) {
                    velocityX = -velocityX * other.entityPhysics.bounciness
                } else {
                    val newVelocityX1 =  (velocityX * (mass - other.entityPhysics.mass) + 2 * other.entityPhysics.mass * other.entityPhysics.velocityX) / (mass + other.entityPhysics.mass)
                    val newVelocityX2 =  (other.entityPhysics.velocityX * (other.entityPhysics.mass - mass) + 2 * mass * velocityX) / (mass + other.entityPhysics.mass)

                    velocityX = newVelocityX1
                    other.entityPhysics.velocityX = newVelocityX2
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

                if (other.entityPhysics.static) {
                    velocityY = -velocityY * other.entityPhysics.bounciness
                } else {
                    val newVelocityY1 = (velocityY * (mass - other.entityPhysics.mass) + 2 * other.entityPhysics.mass * other.entityPhysics.velocityY) / (mass + other.entityPhysics.mass)
                    val newVelocityY2 = (other.entityPhysics.velocityY * (other.entityPhysics.mass - mass) + 2 * mass * velocityY) / (mass + other.entityPhysics.mass)

                    velocityY = -newVelocityY1
                    other.entityPhysics.velocityY = newVelocityY2
                }
            }
        }
    }
}

