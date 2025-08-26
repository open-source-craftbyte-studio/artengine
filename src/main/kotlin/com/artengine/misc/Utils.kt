package com.artengine.misc

import com.artengine.game
import java.awt.Cursor
import java.awt.Font
import java.io.InputStream

@Suppress("unused")
class Utils {
     fun loadFont(fontPath: String, style: Int, size: Int): Font {
        val inputStream: InputStream = this::class.java.getResourceAsStream(fontPath)
            ?: throw IllegalArgumentException("Font file not found at: $fontPath")
        return Font.createFont(Font.TRUETYPE_FONT, inputStream).deriveFont(style, size.toFloat())
    }

    fun setNewCursor(newCursor: Cursor) {
        try {
            game.window.canvas.cursor = newCursor
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error occurred while setting cursor: ${e.message}.")
        }
    }
}