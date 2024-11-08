package com.dev.radziu.graphics

import com.dev.radziu.managers.inputManager
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import javax.imageio.ImageIO
import javax.swing.JFrame

class GameWindow: JFrame() {
    var fullScreen = false
    var windowWidth: Int = 800
    var windowHeight: Int = 600
    var icon = ImageIO.read(javaClass.getResource("/icon.png"))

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