package com.artengine.boot.impl

import java.util.concurrent.locks.LockSupport
import com.artengine.types.misc.EngineState
import com.artengine.boot.IMainLoop
import com.artengine.config.config
import com.artengine.Engine

class MainLoop(val engine: Engine): IMainLoop {
    private var frameTimeNs: Long = 1_000_000_000 / config.defaultFps
    private var realDeltaTime: Float = 0F
    private var currentFPS = 0

    override fun run() {
        var previousFrameTime = System.nanoTime()
        var frameCount = 0
        var lastFPSUpdate = 0L

        while (engine.getState() == EngineState.RUNNING) {
            val frameStart = System.nanoTime()
            realDeltaTime = (frameStart - previousFrameTime) / 1_000_000_000F
            previousFrameTime = frameStart

            updateGame()

            val remainingTime = frameTimeNs - (System.nanoTime() - frameStart)
            if (remainingTime > 1_000_000) {
                LockSupport.parkNanos(remainingTime - 500_000)
            }

            if (System.nanoTime() - lastFPSUpdate >= 1_000_000_000) {
                currentFPS = frameCount
                frameCount = 0
                lastFPSUpdate = System.nanoTime()
            }
            frameCount++
        }
    }

    override fun setTargetFPS(targetFps: Int) {
        frameTimeNs = 1_000_000_000 / targetFps.toLong()
    }

    override fun getCurrentFPS(): Int = currentFPS

    override fun getDeltaTime(): Float = realDeltaTime

    private fun updateGame() {
        engine.sceneManager.earlyUpdate()
        engine.window.repaintCanvas()
        engine.sceneManager.update()
        engine.sceneManager.lateUpdate()
        engine.inputManager.clearShortEvents()
    }
}