package main.kotlin.com.dev.radziu

import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import com.dev.radziu.game

fun main() {
    game.window.title = "CDV Legacy"

    game.refreshRate = 900
//  gameCanvas.fpsCounter = true

    game.window.fullScreen = true
//  game.window.windowWidth = 1920
//  game.window.windowHeight = 1080

    game.run(MAIN_MENU_SCENE)
}