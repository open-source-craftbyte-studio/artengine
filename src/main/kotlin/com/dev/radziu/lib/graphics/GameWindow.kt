package com.dev.radziu.lib.graphics

import com.dev.radziu.lib.managers.inputManager
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import javax.imageio.ImageIO
import javax.swing.JFrame

var gameWindow: GameWindow = GameWindow()

class GameWindow: JFrame() {
    var fullScreen = false
    var windowWidth: Int = 800
    var windowHeight: Int = 600
    var icon = ImageIO.read(javaClass.getResource("/library/icon.png"))

    fun prepare() {
        this.iconImage = icon
        contentPane.add(gameCanvas)
        inputManager.attachToComponent(gameCanvas)
        addWindowListener(object : WindowAdapter() {
            override fun windowClosing(e: WindowEvent?) {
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

            windowWidth = device.displayMode.width
            windowHeight = device.displayMode.height
        }

        setSize(windowWidth, windowHeight)

    }

    fun init() {
        if (fullScreen) {
            val graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment()
            val device: GraphicsDevice = graphicsEnvironment.defaultScreenDevice
            device.fullScreenWindow = this
        } else {
            pack()
        }
        this.isVisible = true
    }
}