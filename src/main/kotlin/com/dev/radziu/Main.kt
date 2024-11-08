package main.kotlin.com.dev.radziu

import com.dev.radziu.lib.game
import com.dev.radziu.lib.managers.sceneManager

fun main() {
    sceneManager.domain = "com.dev.radziu"

    game.window.title = "MyAwesomeGame"
    game.window.fullScreen = true

    game.run()
}