package main.kotlin.com.dev.radziu

import com.dev.radziu.managers.sceneManager
import com.dev.radziu.game

fun main() {
    sceneManager.domain = "main.kotlin.com.dev.radziu"

    game.window.title = "CDV Legacy"
    game.window.fullScreen = true
    game.refreshRate = 166
    game.run()
}