package lib.graphics

import lib.managers.inputManager
import javax.swing.JFrame

var gameWindow: GameWindow = GameWindow()

class GameWindow: JFrame() {
    var windowWidth: Int = 800
    var windowHeight: Int = 600

    fun init() {
        contentPane.add(gameCanvas)
        inputManager.attachToComponent(gameCanvas)
        addWindowListener(object : java.awt.event.WindowAdapter() {
            override fun windowClosing(e: java.awt.event.WindowEvent?) {
                inputManager.detachFromComponent(gameCanvas)
            }
        })

        this.setSize(windowWidth, windowHeight)
        this.defaultCloseOperation = EXIT_ON_CLOSE
        this.isVisible = true
        this.add(gameCanvas)
        this.isResizable = false
        this.pack()
    }
}