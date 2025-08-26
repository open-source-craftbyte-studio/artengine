package com.artengine.graphics

import com.artengine.managers.inputManager
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import javax.swing.JFrame

/**
 * The main application window for the game.
 *
 * [GameWindow] extends [JFrame] and serves as the primary window
 * where all game scenes and UI elements are rendered.
 *
 * It handles window configuration such as size, title, icon and fps counter visibility.
 *
 * Typically, a single instance of [GameWindow] is created and used
 * throughout the lifetime of the game.
 */
@Suppress("unused")
class GameWindow: JFrame() {
    private var icon: BufferedImage? = ImageIO.read(javaClass.getResource("/images/icon.png"))
    private var fullScreen = true

    /**
     * The main drawing surface for the game.
     *
     * [canvas] is an instance of [GameCanvas] attached to the [GameWindow].
     * It is responsible for rendering all game scenes, sprites, and UI elements.
     *
     * Typically, only one canvas is used per game window to manage rendering.
     */
    val canvas: GameCanvas = GameCanvas(this)

    /**
     * The width of the game window in pixels.
     *
     * Can be modified via [setDimensions]. Default is 800.
     * The setter is private to prevent external modifications outside controlled methods.
     */
    var windowWidth: Int = 800
        private set

    /**
     * The height of the game window in pixels.
     *
     * Can be modified via [setDimensions]. Default is 600.
     * The setter is private to prevent external modifications outside controlled methods.
     */
    var windowHeight: Int = 600
        private set

    /**
     * Flag to enable or disable the FPS counter display.
     *
     * Can be toggled using [toggleFpsCounter]. Default is `false`.
     */
    var fpsCounter = false
        private set

    /**
     * Sets the dimensions of the game window.
     *
     * Automatically disables fullscreen mode when called.
     *
     * @param width The desired window width in pixels.
     * @param height The desired window height in pixels.
     */
    fun setDimensions(width: Int, height: Int) {
        fullScreen = false
        windowWidth = width
        windowHeight = height
    }

    /**
     * Enables or disables the FPS counter display.
     *
     * @param value `true` to show FPS counter, `false` to hide.
     */
    fun toggleFpsCounter(value: Boolean) {
        fpsCounter = value
    }

    /**
     * Sets the icon displayed in the game window title bar.
     *
     * @param image The [BufferedImage] to use as the window icon.
     */
    fun setWindowIcon(image: BufferedImage) {
        icon = image
    }

    /**
     * Sets the title of the game window.
     *
     * @param newTitle The string to display in the window title bar.
     */
    fun setWindowTitle(newTitle: String) {
        title = newTitle
    }

    /**
     * Initializes the game window.
     *
     * This function sets up the window properties, applies the title and icon,
     * configures the dimensions, and makes the window visible.
     *
     * It should be called once during the game startup sequence.
     */
    fun init() {
        if (icon != null) {
            this.iconImage = icon
        } else {
            println("The icon has not been set.")
        }

        contentPane.add(canvas)
        inputManager.attachToComponent(canvas)
        addWindowListener(object : WindowAdapter() {
            override fun windowClosing(e: WindowEvent?) {
                inputManager.detachFromComponent(canvas)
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