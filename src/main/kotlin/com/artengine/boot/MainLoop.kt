package com.artengine.boot

import com.artengine.game
import com.artengine.types.input.inputManager
import java.util.concurrent.locks.LockSupport

class MainLoop {
    private var previousFrameTime = System.nanoTime()
    private var lastFpsUpdate = 0L
    private var frameCount = 0
    var frameTimeNs: Long = 1_000_000_000 / 144

    var fps = 0
        private set

    var realDeltaTime: Double = 0.0
        private set


    fun run() {
        while (true) {
            val frameStart = System.nanoTime()
            realDeltaTime = (frameStart - previousFrameTime) / 1_000_000_000.0
            previousFrameTime = frameStart

            updateGame()

            val remainingTime = frameTimeNs - (System.nanoTime() - frameStart)
            if (remainingTime > 1_000_000) {
                LockSupport.parkNanos(remainingTime - 500_000)
            }

            if (System.nanoTime() - lastFpsUpdate >= 1_000_000_000) {
                fps = frameCount
                frameCount = 0
                lastFpsUpdate = System.nanoTime()
            }
            frameCount++
        }
    }

    private fun updateGame() {
        game.sceneManager.earlyUpdate()
        game.window.canvas.repaint()
        game.sceneManager.update()
        game.sceneManager.lateUpdate()
        inputManager.clearShortEvents()
    }
}