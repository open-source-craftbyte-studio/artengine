package com.dev.radziu

import com.dev.radziu.graphics.GameWindow
import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.misc.Intro
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.thread
import kotlin.system.exitProcess

val game: Engine = Engine()

class Engine {
    val window: GameWindow = GameWindow()
    val intro = Intro()
    var refreshRate: Long = 144

    var deltaTime: Double = 0.0
        private set

    fun run(sceneName: String) {
        sceneManager.domain = Throwable().stackTrace[1].className.substringBeforeLast('.')
        window.prepare()

        val initLatch = CountDownLatch(1)
        thread {
            sceneManager.init()
            initLatch.countDown()
        }

        intro.init()
        window.init()

        intro.run {
            initLatch.await()
            val initScene = sceneManager.getSceneByName(sceneName)
            initScene?.mainCamera?.enable()
            initScene?.enable()
        }

        loop()
    }

    fun exit() {
        exitProcess(0)
    }

    private fun loop() {
        var lastTime = System.nanoTime()
        val targetTime = 1_000_000_000.0 /  refreshRate

        while (true) {
            val currentTime = System.nanoTime()
            deltaTime = (currentTime - lastTime) / 1_000_000_000.0
            lastTime = currentTime

            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.earlyUpdate() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.earlyUpdateScene() }

            gameCanvas.repaint()
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.update() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.updateScene() }

            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdate() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdateScene() }

            inputManager.clearShortEvents()

            val elapsedTime = System.nanoTime() - currentTime
            if (elapsedTime < targetTime) {
                Thread.sleep(((targetTime - elapsedTime) / 1_000_000).toLong())
            }
        }
    }
}