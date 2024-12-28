package com.dev.radziu.types.`object`

import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font
import java.awt.Graphics
import java.awt.Graphics2D
import kotlin.math.max
import kotlin.math.min

enum class TextOverflowStyle {
    CLIP,
    TRUNCATE,
    RESIZE,
    WRAP
}

enum class HorizontalAlignment {
    LEFT, CENTER, RIGHT
}

enum class VerticalAlignment {
    TOP, MIDDLE, BOTTOM
}

@Suppress("unused")
open class Text(val parent: GameObject) {
    var text = ""
    var zIndex: Int = 0
    var opacity: Float = 1.0f

    var color: Color? = null
    var stroke: BasicStroke? = null
    var font: Font? = null
    var overflowStyle: TextOverflowStyle = TextOverflowStyle.WRAP
    var horizontalAlignment: HorizontalAlignment = HorizontalAlignment.LEFT
    var verticalAlignment: VerticalAlignment = VerticalAlignment.TOP

    var clipOverflow: Boolean = false // *
    var clipLog: Boolean = false //
    var clipLeft: Int = 0 // *
    var clipRight: Int = 0 // *
    var clipTop: Int = 0 // *
    var clipBottom: Int = 0 // *

    fun set(
        text: String,
        width: Int,
        height: Int,
        color: Color,
        stoke: BasicStroke,
        font: Font,
        overflowStyle: TextOverflowStyle = TextOverflowStyle.TRUNCATE,
        horizontalAlignment: HorizontalAlignment = HorizontalAlignment.LEFT,
        verticalAlignment: VerticalAlignment = VerticalAlignment.TOP,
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
            this.horizontalAlignment = horizontalAlignment
            this.verticalAlignment = verticalAlignment
            this.zIndex = zIndex
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    open fun draw(graphics: Graphics) {
        val textRender = graphics as Graphics2D

        textRender.color = color
        textRender.stroke = stroke
        textRender.font = font

        val fontMetrics = textRender.getFontMetrics(font)
        val textHeight = fontMetrics.height
        val textWidth = fontMetrics.stringWidth(text)

        val startX = when (horizontalAlignment) {
            HorizontalAlignment.LEFT -> parent.x.toInt()
            HorizontalAlignment.CENTER -> parent.x.toInt() + (parent.width - textWidth) / 2
            HorizontalAlignment.RIGHT -> parent.x.toInt() + parent.width - textWidth
        }

        val startY = when (verticalAlignment) {
            VerticalAlignment.TOP -> parent.y.toInt() + fontMetrics.ascent
            VerticalAlignment.MIDDLE -> parent.y.toInt() + (parent.height + textHeight) / 2 - fontMetrics.descent
            VerticalAlignment.BOTTOM -> parent.y.toInt() + parent.height - fontMetrics.descent
        }

        if (clipOverflow) {
            val center = parent.assignedGameScene.mainCamera.getCenterPoint()
            val centerX = center.first
            val centerY = center.second

            val clipX1 = (centerX - clipLeft).toInt()
            val clipY1 = (centerY - clipTop).toInt()
            val clipX2 = (centerX + clipRight).toInt()
            val clipY2 = (centerY + clipBottom).toInt()

            if (clipLog) {
                textRender.color = Color.RED
                textRender.drawRect(clipX1, clipY1, clipX2 - clipX1, clipY2 - clipY1)
            }

            val textX1 = startX
            val textY1 = startY - textHeight
            val textX2 = startX + textWidth
            val textY2 = startY

            val visibleX1 = max(clipX1, textX1)
            val visibleY1 = max(clipY1, textY1)
            val visibleX2 = min(clipX2, textX2)
            val visibleY2 = min(clipY2, textY2)

            if (visibleX1 < visibleX2 && visibleY1 < visibleY2) {
                val originalClip = textRender.clip
                textRender.clipRect(visibleX1, visibleY1, visibleX2 - visibleX1, visibleY2 - visibleY1)

                when (overflowStyle) {
                    TextOverflowStyle.CLIP -> {
                        textRender.drawString(text, startX, startY)
                    }

                    TextOverflowStyle.TRUNCATE -> {
                        var truncatedText = text
                        var truncatedWidth = fontMetrics.stringWidth(truncatedText)

                        while (truncatedWidth > (visibleX2 - visibleX1) && truncatedText.isNotEmpty()) {
                            truncatedText = truncatedText.dropLast(1)
                            truncatedWidth = fontMetrics.stringWidth("$truncatedText...")
                        }

                        truncatedText += if (truncatedText.length < text.length) "..." else ""
                        textRender.drawString(truncatedText, startX, startY)
                    }

                    TextOverflowStyle.RESIZE -> {
                        var currentFont = font ?: Font("Arial", Font.BOLD, 16)

                        while (textRender.getFontMetrics(currentFont).stringWidth(text) > (visibleX2 - visibleX1) && currentFont.size > 1) {
                            currentFont = currentFont.deriveFont(currentFont.size2D - 1)
                        }

                        textRender.font = currentFont
                        textRender.drawString(text, startX, startY)
                    }

                    TextOverflowStyle.WRAP -> {
                        val words = text.split(" ")
                        val lineHeight = fontMetrics.height
                        var currentLine = ""
                        var yPosition = startY

                        for (word in words) {
                            val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                            val lineWidth = fontMetrics.stringWidth(testLine)

                            if (lineWidth <= (visibleX2 - visibleX1)) {
                                currentLine = testLine
                            } else {
                                textRender.drawString(currentLine, startX, yPosition)
                                currentLine = word
                                yPosition += lineHeight

                                if (yPosition > visibleY2) break
                            }
                        }

                        if (yPosition <= visibleY2) {
                            textRender.drawString(currentLine, startX, yPosition)
                        }
                    }
                }

                textRender.clip = originalClip
            }
        } else {

            when (overflowStyle) {
                TextOverflowStyle.CLIP -> {
                    textRender.drawString(text, startX, startY)
                }

                TextOverflowStyle.TRUNCATE -> {
                    var truncatedText = text
                    var textWidth = fontMetrics.stringWidth(truncatedText)

                    while (textWidth > parent.width && truncatedText.isNotEmpty()) {
                        truncatedText = truncatedText.dropLast(1)
                        textWidth = fontMetrics.stringWidth("$truncatedText...")
                    }

                    truncatedText += if (truncatedText.length < text.length) "..." else ""
                    textRender.drawString(truncatedText, startX, startY)
                }

                TextOverflowStyle.RESIZE -> {
                    var currentFont = font ?: Font("Arial", Font.BOLD, 16)

                    while (textRender.getFontMetrics(currentFont).stringWidth(text) > parent.width && currentFont.size > 1) {
                        currentFont = currentFont.deriveFont(currentFont.size2D - 1)
                    }

                    textRender.font = currentFont
                    textRender.drawString(text, startX, startY)
                }

                TextOverflowStyle.WRAP -> {
                    val words = text.split(" ")
                    val lineHeight = fontMetrics.height
                    var currentLine = ""
                    var yPosition = startY

                    for (word in words) {
                        val testLine = if (currentLine.isEmpty()) word else "$currentLine $word"
                        val lineWidth = fontMetrics.stringWidth(testLine)

                        if (lineWidth <= parent.width) {
                            currentLine = testLine
                        } else {
                            textRender.drawString(currentLine, startX, yPosition)
                            currentLine = word
                            yPosition += lineHeight

                            if (yPosition > parent.y.toInt() + parent.height) break
                        }
                    }

                    if (yPosition <= parent.y.toInt() + parent.height) {
                        textRender.drawString(currentLine, startX, yPosition)
                    }
                }
            }
        }
    }
}
