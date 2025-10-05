package com.artengine.types.entity.impl

import com.artengine.types.entity.IEntityAnimationManager
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
open class EntityAnimationManager(private val parent: Entity): IEntityAnimationManager {
    private val entityAnimations = ConcurrentLinkedQueue<EntityAnimation>()
    var currentPlayedEntityAnimation: EntityAnimation? = null
        private set

    fun addAnimation(name: String, path: String, ext: String, frames: Int, fpsRate: Int = 60) {
        val newEntityAnimation = EntityAnimation(name, parent, fpsRate)
        newEntityAnimation.setFramesPaths(path, ext, frames)

        entityAnimations.add(newEntityAnimation)
    }

    fun playAnimation(name: String) {
        currentPlayedEntityAnimation = entityAnimations.firstOrNull { it.name == name }
        if (currentPlayedEntityAnimation == null) {
            error("Animation not found: $name")
        }

        currentPlayedEntityAnimation?.frame = 0
    }

    fun clearAnimation() {
        currentPlayedEntityAnimation = null
        parent.getSprite().sprite = parent.getSprite().defaultSprite
    }

    fun updateAnimation() {
        if (currentPlayedEntityAnimation != null) {
            currentPlayedEntityAnimation?.updateFrame()
        }
    }
}