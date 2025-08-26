package com.artengine.graphics

import com.artengine.managers.inputManager
import java.awt.Cursor
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import javax.swing.JFrame

class GameWindow: JFrame() {
    var fullScreen = false
    var windowWidth: Int = 800
    var windowHeight: Int = 600
    var icon: BufferedImage? = ImageIO.read(javaClass.getResource("/images/icon.png"))
    var fpsCounter = false

    fun init() {
        if (icon != null) {
            this.iconImage = icon
        } else {
            println("The icon has not been set.")
        }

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

    fun run() {
        if (fullScreen) {
            val graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment()
            val device: GraphicsDevice = graphicsEnvironment.defaultScreenDevice
            device.fullScreenWindow = this
        } else {
            pack()
        }
        this.isVisible = true
    }

    fun setNewCursor(newCursor:  Cursor) {
        try {
            gameCanvas.cursor = newCursor
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error occurred while setting cursor: ${e.message}.")
        }
    }
}