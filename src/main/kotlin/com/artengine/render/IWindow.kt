package com.artengine.render

import com.artengine.render.impl.Window
import java.awt.Cursor
import java.awt.image.BufferedImage

/**
 * The main application window for the game.
 *
 * [Window] extends [javax.swing.JFrame] and serves as the primary window
 * where all game scenes and UI elements are rendered.
 *
 * It handles window configuration such as size, title, icon and fps counter visibility.
 *
 * Typically, a single instance of [Window] is created and used
 * throughout the lifetime of the game.
 */
interface IWindow {
    /**
     * Sets the dimensions of the game window.
     *
     * Automatically disables fullscreen mode when called.
     *
     * @param width The desired window width in pixels.
     * @param height The desired window height in pixels.
     */
    fun setDimensions(width: Double, height: Double): Unit

    /**
     * TODO
     */
    fun getDimensions(): Pair<Double, Double>

    /**
     * Enables or disables the FPS counter display.
     *
     * @param value `true` to show FPS counter, `false` to hide.
     */
    fun toggleFpsCounter(value: Boolean): Unit

    /**
     * TODO
     */
    fun isFpsCounterEnabled(): Boolean
    /**
     * Sets the icon displayed in the game window title bar.
     *
     * @param image The [BufferedImage] to use as the window icon.
     */
    fun setWindowIcon(image: BufferedImage): Unit

    /**
     * Sets the title of the game window.
     *
     * @param newTitle The string to display in the window title bar.
     */
    fun setWindowTitle(newTitle: String)

    /**
     * Initializes the game window.
     *
     * This function sets up the window properties, applies the title and icon,
     * configures the dimensions, and makes the window visible.
     *
     * It should be called once during the game startup sequence.
     */
    fun init()

    /**
     * TODO
     */
    fun repaintCanvas()

    /**
     * TODO
     */
    fun setCursor(cursor: Cursor): Unit
}