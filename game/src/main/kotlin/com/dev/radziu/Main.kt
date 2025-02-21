package main.kotlin.com.dev.radziu

import com.dev.radziu.managers.sceneManager
import com.dev.radziu.game
import com.dev.radziu.graphics.gameCanvas
import main.kotlin.com.dev.radziu.services.saveManager

fun main() {
    sceneManager.domain = "main.kotlin.com.dev.radziu"

    game.window.title = "CDV Legacy"
    game.window.fullScreen = true
    gameCanvas.fpsCounter = true
    game.refreshRate = 100000
    game.run()
}