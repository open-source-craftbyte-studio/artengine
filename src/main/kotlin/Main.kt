package main.kotlin

import main.kotlin.lib.game

fun main() {
    game.window.title = "MyAwesomeGame"
    game.window.fullScreen = true

    game.run()
}