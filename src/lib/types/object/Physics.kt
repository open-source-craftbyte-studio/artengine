package lib.types.`object`

import lib.deltaTime

class Physics(private val parent: GameObject) {
    private val previousCollisions = mutableSetOf<GameObject>()

    var enabled: Boolean = false
    var static: Boolean = false

    var velocityX: Double = 0.0
    var velocityY: Double = 0.0
    var friction: Double = 0.99
    var mass: Double = 0.2
    var bounciness: Double = 0.0
    val gravity: Double = 9.8

    fun updatePhysics() {
        if (!enabled || static) return

        // TODO BUG - when obj is on static platform and other 2obj is on him the obj is going into platform
        velocityY += gravity * mass

        velocityX *= friction
        velocityY *= friction

        parent.x += velocityX * deltaTime
        parent.y += velocityY * deltaTime
    }

    fun addForce(forceX: Double, forceY: Double) {
        velocityX += forceX / mass
        velocityY += forceY / mass
    }

    private fun isColliding(other: GameObject): Boolean {
        return parent.x < other.x + other.width &&
                parent.x + parent.width > other.x &&
                parent.y < other.y + other.height &&
                parent.y + parent.height > other.y
    }

    fun updateCollisions(gameObjects: List<GameObject>) {
        val currentCollisions = mutableSetOf<GameObject>()

        for (other in gameObjects) {
            if (other != parent && isColliding(other)) {
                if (!previousCollisions.contains(other)) {
                    parent.onEnterCollision(other)
                }

                if (enabled  && !static && other.physics.enabled) resolveCollision(other)
                parent.onCollision(other)
                currentCollisions.add(other)
            }
        }

        for (previous in previousCollisions) {
            if (!currentCollisions.contains(previous)) {
                parent.onLeaveCollision(previous)
            }
        }

        previousCollisions.clear()
        previousCollisions.addAll(currentCollisions)
    }

    private fun resolveCollision(other: GameObject) {
        val overlapRight = (parent.x + parent.width) - other.x
        val overlapLeft = other.x + other.width - parent.x
        val overlapBottom = (parent.y + parent.height) - other.y
        val overlapTop = other.y + other.height - parent.y

        if (minOf(overlapRight, overlapLeft) < minOf(overlapTop, overlapBottom)) {
            if (overlapRight < overlapLeft) {
                parent.x = other.x - parent.width
            } else {
                parent.x = other.x + other.width
            }

            if (other.physics.static) {
                velocityX = -velocityX * other.physics.bounciness
            } else {
                val newVelocityX1 = (velocityX * (mass - other.physics.mass) + 2 * other.physics.mass * other.physics.velocityX) / (mass + other.physics.mass)
                val newVelocityX2 = (other.physics.velocityX * (other.physics.mass - mass) + 2 * mass * velocityX) / (mass + other.physics.mass)

                velocityX = newVelocityX1
                other.physics.velocityX = newVelocityX2
            }
        } else {
            if (overlapBottom < overlapTop) {
                parent.y = other.y - parent.height
            } else {
                parent.y = other.y + other.height
            }

            if (other.physics.static) {
                velocityY = -velocityY * other.physics.bounciness
            } else {
                val newVelocityY1 = (velocityY * (mass - other.physics.mass) + 2 * other.physics.mass * other.physics.velocityY) / (mass + other.physics.mass)
                val newVelocityY2 = (other.physics.velocityY * (other.physics.mass - mass) + 2 * mass * velocityY) / (mass + other.physics.mass)

                velocityY = newVelocityY1
                other.physics.velocityY = newVelocityY2
            }
        }
    }
}