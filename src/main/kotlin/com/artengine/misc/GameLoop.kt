package com.artengine.misc

import com.artengine.graphics.gameCanvas
import com.artengine.managers.inputManager
import com.artengine.managers.sceneManager
import java.util.concurrent.locks.LockSupport

class GameLoop {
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
        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.earlyUpdate() }
        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.earlyUpdateScene() }

        gameCanvas.repaint()
        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.update() }
        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.updateScene() }

        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdate() }
        sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdateScene() }

        inputManager.clearShortEvents()
    }
}