package main.kotlin.com.dev.radziu

import com.dev.radziu.managers.sceneManager
import com.dev.radziu.game

fun main() {
    sceneManager.domain = "main.kotlin.com.dev.radziu"
    game.window.title = "CDV Legacy"

    game.refreshRate = 900
    game.window.fullScreen = true
//    gameCanvas.fpsCounter = true

//  game.window.windowWidth = 1920
//  game.window.windowHeight = 1080

    game.run()
}