package com.dev.radziu.lib.managers

import com.dev.radziu.lib.types.`object`.Animation
import com.dev.radziu.lib.types.`object`.GameObject
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
open class AnimationManager(private val parent: GameObject) {
    private val animations = ConcurrentLinkedQueue<Animation>()
    var currentPlayedAnimation: Animation? = null
        private set

    fun addAnimation(name: String, path: String, ext: String, frames: Int, fpsRate: Int = 60) {
        val newAnimation = Animation(name, parent, fpsRate)
        newAnimation.setFramesPaths(path, ext, frames)

        animations.add(newAnimation)
    }

    fun playAnimation(name: String) {
        currentPlayedAnimation = animations.firstOrNull { it.name == name }
        if (currentPlayedAnimation == null) {
            error("Animation not found: $name")
        }

        currentPlayedAnimation?.frame = 0
    }

    fun clearAnimation() {
        currentPlayedAnimation = null
        parent.sprite.sprite = parent.sprite.defaultSprite
    }

    fun updateAnimation() {
        if (currentPlayedAnimation != null) {
            currentPlayedAnimation?.updateFrame()
        }
    }
}