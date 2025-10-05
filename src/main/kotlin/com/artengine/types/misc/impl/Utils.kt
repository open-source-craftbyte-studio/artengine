package com.artengine.types.misc.impl

import com.artengine.Engine
import com.artengine.types.misc.IUtils
import java.awt.Cursor
import java.awt.Font
import java.awt.image.BufferedImage
import java.io.InputStream
import javax.imageio.ImageIO

/**
 * Core utility class for general game engine operations.
 * Contains reusable helper methods for common tasks like resource loading, input handling,
 * and other cross-cutting concerns.
 */
@Suppress("unused")
class Utils(private val engine: Engine): IUtils {
    /**
     * Loads a TrueType font from resources and derives it with specified style and size.
     *
     * @param fontPath Path to the font file in resources (e.g., "/fonts/retro.ttf")
     * @param style Font style constant from [java.awt.Font] (e.g., [java.awt.Font.BOLD])
     * @param size Desired font size in points
     * @return New [java.awt.Font] object with applied style and size
     * @throws IllegalArgumentException If the font file is not found
     */
     fun loadFont(fontPath: String, style: Int, size: Double): Font {
        val inputStream: InputStream = this::class.java.getResourceAsStream(fontPath)
            ?: throw IllegalArgumentException("Font file not found at: $fontPath")
        return Font.createFont(Font.TRUETYPE_FONT, inputStream).deriveFont(style, size.toFloat())
    }

    fun loadImage(imageFile: String): BufferedImage {
        return ImageIO.read(javaClass.getResource(imageFile))
    }

    /**
     * Attempts to change the cursor of the game window.
     * Fails silently with stack trace if the operation is unsupported.
     *
     * @param newCursor Predefined cursor from [java.awt.Cursor] (e.g., [java.awt.Cursor.HAND_CURSOR])
     */
    fun setNewCursor(newCursor: Cursor) {
        try {
            engine.window.canvas.cursor = newCursor
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error occurred while setting cursor: ${e.message}.")
        }
    }
}