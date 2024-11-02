package lib

import lib.graphics.*
import lib.managers.inputManager
import lib.managers.sceneManager
import java.io.File
import javax.swing.ImageIcon
import kotlin.system.exitProcess

val game = Lib()

class Lib {
    var window: GameWindow = gameWindow
    var refreshRate: Long = 144

    var deltaTime: Double = 0.0
        private set

    init {
        val icon = ImageIcon(File("./src/${this::class.java.`package`.name.replace('.', '/')}/icon/icon.png").absolutePath)
        window.iconImage = icon.image
    }

    fun run() {
        window.prepare()
        sceneManager.init()
        window.init()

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

            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.update() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.updateScene() }

            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdate() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.lateUpdateScene() }

            inputManager.clearShortEvents()
            gameCanvas.repaint()

            val elapsedTime = System.nanoTime() - currentTime
            if (elapsedTime < targetTime) {
                Thread.sleep(((targetTime - elapsedTime) / 1_000_000).toLong())
            }
        }
    }
}