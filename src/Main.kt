import lib.game
import javax.imageio.ImageIO

class MyAwesomeGame {
    init {
        game.window.title = "MyAwesomeGame"
        game.window.fullScreen = true

        game.run()
    }
}

fun main() {
    MyAwesomeGame()
}
