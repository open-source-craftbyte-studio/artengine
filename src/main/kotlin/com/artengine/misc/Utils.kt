package com.artengine.misc

import java.awt.Font
import java.io.InputStream

val utils = Utils()

class Utils {
     fun loadFont(fontPath: String, style: Int, size: Int): Font {
        val inputStream: InputStream = this::class.java.getResourceAsStream(fontPath)
            ?: throw IllegalArgumentException("Font file not found at: $fontPath")
        return Font.createFont(Font.TRUETYPE_FONT, inputStream).deriveFont(style, size.toFloat())
    }
}