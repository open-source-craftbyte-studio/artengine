package main.kotlin.lib.managers

import main.kotlin.lib.types.`object`.Animation
import main.kotlin.lib.types.`object`.GameObject
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
open class AnimationManager(private val parent: GameObject) {
    private val animations = ConcurrentLinkedQueue<Animation>()
    private var currentPlayedAnimation: Animation? = null
    var fpsRate: Int = 60

    fun addAnimation(name: String, path: String, ext: String, frames: Int) {
        val newAnimation = Animation(name, parent)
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