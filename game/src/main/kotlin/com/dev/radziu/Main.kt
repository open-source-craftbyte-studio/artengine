package main.kotlin.com.dev.radziu

import com.dev.radziu.managers.sceneManager
import com.dev.radziu.game
import com.dev.radziu.graphics.gameCanvas

fun main() {
    sceneManager.domain = "main.kotlin.com.dev.radziu"
    game.window.title = "CDV Legacy"

    gameCanvas.fpsCounter = true
    game.refreshRate = 500
    game.window.fullScreen = true

//  game.window.windowWidth = 1920
//  game.window.windowHeight = 1080

    game.run()
}