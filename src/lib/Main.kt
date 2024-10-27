package lib

import lib.graphics.*
import lib.managers.sceneManager

val game = Lib()
var deltaTime: Double = 0.0

class Lib {
    var window: GameWindow = gameWindow
    var refreshRate: Long = 144

    fun run() {
        sceneManager.init()
        window.init()

        loop()
    }

    private fun loop() {
        var lastTime = System.nanoTime()
        val targetTime = 1_000_000_000.0 /  refreshRate

        while (true) {
            val currentTime = System.nanoTime()
            deltaTime = (currentTime - lastTime) / 1_000_000_000.0
            lastTime = currentTime

            sceneManager.gameScenes.forEach { scene -> scene.earlyUpdate() }
            sceneManager.gameScenes.forEach { scene -> scene.earlyUpdateScene() }

            sceneManager.gameScenes.forEach { scene -> scene.update() }
            sceneManager.gameScenes.forEach { scene -> scene.updateScene() }

            sceneManager.gameScenes.forEach { scene -> scene.lateUpdate() }
            sceneManager.gameScenes.forEach { scene -> scene.lateUpdateScene() }

            gameCanvas.repaint()

            val elapsedTime = System.nanoTime() - currentTime
            if (elapsedTime < targetTime) {
                Thread.sleep(((targetTime - elapsedTime) / 1_000_000).toLong())
            }
        }
    }
}