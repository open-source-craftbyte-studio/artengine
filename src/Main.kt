import lib.game
import lib.managers.sceneManager
import scenes.SceneOne
import scenes.SceneTwo
import javax.imageio.ImageIO

class MyAwesomeGame {
    init {
        game.window.title = "MyAwesomeGame"
        game.window.fullScreen = true

        game.window.iconImage = ImageIO.read(javaClass.getResource("/library/icon.png"))

        sceneManager.gameScenes.add(SceneOne())
        sceneManager.gameScenes.add(SceneTwo())

        game.run()
    }
}

fun main() {
    MyAwesomeGame()
}
