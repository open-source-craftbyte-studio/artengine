import lib.game

fun main() {
    game.window.title = "My new Game"
    game.window.windowWidth = 800
    game.window.windowHeight = 600
    game.window.fullScreen = true

    game.run()
}