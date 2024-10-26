import com.gameEngineLib.Lib

fun main() {
    val game = Lib()
    game.window.title = "My new Game"
    game.window.windowWidth = 800
    game.window.windowHeight = 800
    game.window.refreshRate = 260

    game.start()
}