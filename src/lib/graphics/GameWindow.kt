package lib.graphics

import lib.managers.inputManager
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import javax.swing.JFrame

var gameWindow: GameWindow = GameWindow()

class GameWindow: JFrame() {
    var fullScreen = false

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

        this.defaultCloseOperation = EXIT_ON_CLOSE
        gameCanvas.isFocusable = true

        this.isResizable = false

        if (fullScreen) {
            isUndecorated = true
            val graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment()
            val device: GraphicsDevice = graphicsEnvironment.defaultScreenDevice
            device.fullScreenWindow = this
        } else {
            setSize(windowWidth, windowHeight)
            pack()
        }

        this.isVisible = true
    }
}