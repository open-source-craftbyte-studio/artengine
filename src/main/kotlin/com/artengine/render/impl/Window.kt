package com.artengine.render.impl

import com.artengine.Engine
import com.artengine.config.config
import com.artengine.render.IWindow
import java.awt.Cursor
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import javax.swing.JFrame

@Suppress("unused")
class Window(private val engine: Engine): JFrame(), IWindow {
    private val canvas: Canvas = Canvas(engine, this)

    private var icon: BufferedImage? = ImageIO.read(javaClass.getResource(config.logoPath))
    private var fullScreen = true

    private var windowWidth: Int = 800
    private var windowHeight: Int = 600

    private var fpsCounter = false

    override fun isFpsCounterEnabled() = fpsCounter

    override fun setDimensions(width: Int, height: Int) {
        fullScreen = false
        windowWidth = width
        windowHeight = height
    }

    override fun getDimensions(): Pair<Int, Int> {
        return Pair(windowWidth, windowHeight)
    }

    override fun setCursor(cursor: Cursor) {
        canvas.cursor = cursor
    }

    override fun toggleFpsCounter(value: Boolean) {
        fpsCounter = value
    }

    override fun setWindowIcon(image: BufferedImage) {
        icon = image
    }

    override fun setWindowTitle(newTitle: String) {
        title = newTitle
    }

    override fun repaintCanvas() {
        canvas.repaint()
    }

    override fun init() {
        if (icon != null) {
            this.iconImage = icon
        } else {
            println("The icon has not been set.")
        }

        contentPane.add(canvas)
        engine.inputManager.attachToComponent(canvas)
        addWindowListener(object : WindowAdapter() {
            override fun windowClosing(e: WindowEvent?) {
                engine.inputManager.detachFromComponent(canvas)
            }
        })

        this.defaultCloseOperation = EXIT_ON_CLOSE
        canvas.isFocusable = true

        this.isResizable = false

        if (fullScreen) {
            isUndecorated = true
            val graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment()
            val device: GraphicsDevice = graphicsEnvironment.defaultScreenDevice

            windowWidth = device.displayMode.width
            windowHeight = device.displayMode.height
        }

        setSize(windowWidth, windowHeight)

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