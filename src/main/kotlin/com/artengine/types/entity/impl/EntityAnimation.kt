package com.artengine.types.entity.impl

import com.artengine.types.entity.IEntityAnimation
import java.awt.image.BufferedImage
import javax.imageio.ImageIO

@Suppress("unused")
class EntityAnimation(
    val name: String,
    private val parent: Entity,
    var fpsRate: Int,
): IEntityAnimation {
    private val frames = mutableListOf<BufferedImage>()
    var frame = 0
    private var lastUpdateTime = System.nanoTime()

    val initialFpsRate = fpsRate
    private fun frameInterval(): Long = 1_000_000_000L / fpsRate

    fun updateFrame() {
        val currentTime = System.nanoTime()
        if (currentTime - lastUpdateTime >= frameInterval()) {
            parent.getSprite().sprite = frames[frame]
            frame = (frame + 1) % frames.size
            lastUpdateTime = currentTime
        }
    }

    fun setFramesPaths(mainPath: String, extension: String, lastFrame: Int) {
        frames.clear()
        for (i in 0..lastFrame) {
            val padded = "%04d".format(i)
            val resource = javaClass.getResource("$mainPath$padded$extension")
                ?: error("Missing frame: $mainPath$padded$extension")
            frames.add(ImageIO.read(resource))
        }
    }
}