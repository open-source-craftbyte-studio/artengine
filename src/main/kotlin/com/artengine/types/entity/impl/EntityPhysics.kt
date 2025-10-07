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

        val effectiveFriction = friction.pow(engine.getDeltaTime().toDouble())
        velocityX *= effectiveFriction
        velocityY *= effectiveFriction

        parent.setPosition(
            velocityX * engine.getDeltaTime(),
            velocityY * engine.getDeltaTime()
        )
    }

    fun addForce(forceX: Double, forceY: Double) {
        velocityX += (forceX / mass) * engine.getDeltaTime()
        velocityY += (forceY / mass) * engine.getDeltaTime()
    }

    private fun isColliding(other: Entity): Boolean {
        val parentDimensions = parent.getDimensions()
        val parentPosition = parent.getPosition()
        val otherDimensions = other.getDimensions()
        val otherPosition = other.getPosition()

        return parentPosition.first < otherPosition.first + otherDimensions.first &&
                parentPosition.first + parentDimensions.first > otherPosition.first &&
                parentPosition.second < otherPosition.second + otherDimensions.second &&
                parentPosition.second + parentDimensions.second > otherPosition.second
    }

    fun updateCollisions(entities: ConcurrentLinkedQueue<Entity>) {
        val currentCollisions = reusableCollisionList
        currentCollisions.clear()

        var foundGroundCollision = false

        val iterator = entities.iterator()
        while (iterator.hasNext()) {
            val other = iterator.next()
            if (other !== parent && isColliding(other)) {
                if (parent.getPosition().second + parent.getDimensions().second <= other.getPosition().second + 0.5f) {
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

                if (enabled && !static && other.getPhysics().enabled) resolveCollision(other)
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
        val parentDimensions = parent.getDimensions()
        val parentPosition = parent.getPosition()
        val otherDimensions = other.getDimensions()
        val otherPosition = other.getPosition()
        
        val overlapRight = (parentPosition.first + parentDimensions.first) - otherPosition.first
        val overlapLeft = otherPosition.first + otherDimensions.first - parentPosition.first
        val overlapBottom = (parentPosition.second + parentDimensions.first) - otherPosition.second
        val overlapTop = otherPosition.second + otherDimensions.second - parentPosition.second

        val sticking = collisionDurationWith(other) > 0.2f

        if (minOf(overlapRight, overlapLeft) < minOf(overlapTop, overlapBottom)) {
            if ((overlapRight < overlapLeft && velocityX > 0) || (overlapLeft < overlapRight && velocityX < 0)) {
                if (overlapRight < overlapLeft) {
                    parent.setPosition(otherPosition.first - parentDimensions.first, parent.getPosition().second)
                } else {
                    parent.setPosition(otherPosition.first + otherDimensions.first, parent.getPosition().second)
                }

                if (sticking) {
                    velocityX = 0.0
                    return
                }

                if (other.getPhysics().static) {
                    velocityX = -velocityX * other.getPhysics().bounciness
                } else {
                    val newVelocityX1 =  (velocityX * (mass - other.getPhysics().mass) + 2 * other.getPhysics().mass * other.getPhysics().velocityX) / (mass + other.getPhysics().mass)
                    val newVelocityX2 =  (other.getPhysics().velocityX * (other.getPhysics().mass - mass) + 2 * mass * velocityX) / (mass + other.getPhysics().mass)

                    velocityX = newVelocityX1
                    other.getPhysics().velocityX = newVelocityX2
                }
            }
        } else {
            if ((overlapBottom < overlapTop && velocityY > 0) || (overlapTop < overlapBottom && velocityY < 0)) {
                if (overlapBottom < overlapTop) {
                    parent.setPosition(parent.getPosition().first, otherPosition.second - parent.getPosition().second)
                } else {
                    parent.setPosition(parent.getPosition().first, otherPosition.second + other.getPosition().second)
                }

                if (sticking) {
                    velocityY = 0.0
                    return
                }

                if (other.getPhysics().static) {
                    velocityY = -velocityY * other.getPhysics().bounciness
                } else {
                    val newVelocityY1 = (velocityY * (mass - other.getPhysics().mass) + 2 * other.getPhysics().mass * other.getPhysics().velocityY) / (mass + other.getPhysics().mass)
                    val newVelocityY2 = (other.getPhysics().velocityY * (other.getPhysics().mass - mass) + 2 * mass * velocityY) / (mass + other.getPhysics().mass)

                    velocityY = -newVelocityY1
                    other.getPhysics().velocityY = newVelocityY2
                }
            }
        }
    }
}

