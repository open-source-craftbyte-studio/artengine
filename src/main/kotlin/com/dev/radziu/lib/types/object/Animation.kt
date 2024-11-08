package com.dev.radziu.lib.types.`object`

import java.util.concurrent.ConcurrentLinkedQueue
import javax.imageio.ImageIO

@Suppress("unused")
class Animation(
    val name: String,
    private val parent: GameObject,
    var fpsRate: Int,
) {
    private var framePaths = ConcurrentLinkedQueue<String>()
    var frame = 0
    private var lastFrame = 0
    private var lastUpdateTime = System.nanoTime()

    val initialFpsRate = fpsRate

    private fun frameInterval(): Int {
        return 1_000_000_000 / fpsRate
    }

    fun updateFrame() {
        val currentTime = System.nanoTime()
        val elapsed = currentTime - lastUpdateTime

        if (elapsed >= frameInterval()) {
            val source = javaClass.getResource(framePaths.elementAt(frame))
                ?: error("Frame ${framePaths.elementAt(frame)} does not exist")
            parent.sprite.sprite = ImageIO.read(source)
            frame += 1
            if (frame >= framePaths.size) {
                frame = 0
            }
            lastUpdateTime = currentTime
        }
    }

    fun setFramesPaths(mainPath: String, extension: String, lastFrame: Int) {
        this.lastFrame = lastFrame
        for (frameNumber in 0..<lastFrame + 1) {
            val padded = String.format("%04d", frameNumber)
            framePaths.add("$mainPath$padded$extension")
        }
    }
}

