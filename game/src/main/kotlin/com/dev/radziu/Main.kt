package main.kotlin.com.dev.radziu

import com.dev.radziu.managers.sceneManager
import com.dev.radziu.game


 fun main() {
//        println(r::class.java.packageName)
    sceneManager.domain = "main.kotlin.com.dev.radziu"

    game.window.title = "MyAwesomeGame"
    game.window.fullScreen = true

    game.run()
}

