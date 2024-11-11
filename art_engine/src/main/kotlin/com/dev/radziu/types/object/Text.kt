package com.dev.radziu.types.`object`

import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font
import java.awt.Graphics
import java.awt.Graphics2D

enum class TextOverflowStyle {
    CLIP,
    TRUNCATE,
    RESIZE,
    WRAP
}

@Suppress("unused")
class Text(private val parent: GameObject) {
    var text = ""
    var zIndex: Int = 0

    var color: Color? = null
    var stroke: BasicStroke? = null
    var font: Font? = null
    var overflowStyle: TextOverflowStyle = TextOverflowStyle.WRAP

    fun set(
        text: String,
        width: Int,
        height: Int,
        color: Color,
        stoke: BasicStroke,
        font: Font,
        overflowStyle: TextOverflowStyle = TextOverflowStyle.TRUNCATE,
        zIndex: Int = 10,

        ) {
        try {
            this.text = text
            parent.width = width
            parent.height = height
            this.color = color
            this.stroke = stoke
            this.font = font
            this.overflowStyle = overflowStyle
            this.zIndex = zIndex
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun draw(graphics: Graphics) {
        val textRender = graphics as Graphics2D

        textRender.color = color
        textRender.stroke = stroke
        textRender.font = font

        when (overflowStyle) {
            TextOverflowStyle.CLIP -> {
                val originalClip = textRender.clip
                textRender.clipRect(parent.x.toInt(), parent.y.toInt(), parent.width, parent.height)

                textRender.drawString(
                    text,
                    parent.x.toInt(),
                    parent.y.toInt() + textRender.fontMetrics.ascent
                )

                textRender.clip = originalClip
            }

            TextOverflowStyle.TRUNCATE -> {
                var truncatedText = text
                val fontMetrics = textRender.getFontMetrics(font)
                var textWidth = fontMetrics.stringWidth(truncatedText)

                while (textWidth > parent.width && truncatedText.isNotEmpty()) {
                    truncatedText = truncatedText.dropLast(1)
                    textWidth = fontMetrics.stringWidth("$truncatedText...")
                }
                truncatedText += if (truncatedText.length < text.length) "..." else ""

                textRender.drawString(
                    truncatedText,
                    parent.x.toInt(),
                    parent.y.toInt() + fontMetrics.ascent
                )
            }

            TextOverflowStyle.RESIZE -> {
                var currentFont = font ?: Font("Arial", Font.BOLD, 16)

                while (textRender.getFontMetrics(currentFont)
                        .stringWidth(text) > parent.width && currentFont.size > 1
                ) {
                    currentFont = currentFont.deriveFont(currentFont.size2D - 1)
                }

                textRender.font = currentFont
                textRender.drawString(
                    text,
                    parent.x.toInt(),
                    parent.y.toInt() + textRender.fontMetrics.ascent
                )
            }

            TextOverflowStyle.WRAP -> {
                val fontMetrics = textRender.getFontMetrics(font)
                val words = text.split(" ")
                val lineHeight = fontMetrics.height
                var currentLine = ""
                var yPosition = parent.y.toInt() + fontMetrics.ascent

                for (word in words) {
                    val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                    val lineWidth = fontMetrics.stringWidth(testLine)

                    if (lineWidth <= parent.width) {
                        currentLine = testLine
                    } else {
                        textRender.drawString(
                            currentLine,
                            parent.x.toInt(),
                            yPosition
                        )
                        currentLine = word
                        yPosition += lineHeight

                        if (yPosition > parent.y.toInt() + parent.height) break
                    }
                }

                if (yPosition <= parent.y.toInt() + parent.height) {
                    textRender.drawString(
                        currentLine,
                        parent.x.toInt(),
                        yPosition
                    )
                }
            }
        }
    }
}