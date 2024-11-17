package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.Text
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font
import java.awt.Graphics
import java.awt.Graphics2D

class SpeechBubbleAbstract(gameObject:  GameObject): Text(gameObject)  {
    val  borderWidth: Float = 3f
    val widthPadding: Int = 5
    val heightPadding: Int = 5
    val pointerHeight: Int = 10

    override fun draw(graphic: Graphics) {
        val graphics = graphic as Graphics2D

        graphics.font = Font("Arial", Font.BOLD, 14)

        val fontMetrics = graphics.fontMetrics
        val textWidth = fontMetrics.stringWidth(text)
        val textHeight = fontMetrics.height

        val bubbleWidth = textWidth + widthPadding * 2
        val bubbleHeight = textHeight + heightPadding * 2

        val bubbleX = parent.x
        val bubbleY = parent.y - bubbleHeight - pointerHeight

        graphics.stroke = BasicStroke(borderWidth)
        graphics.color = Color.BLACK
        graphics.drawRoundRect(bubbleX.toInt(), bubbleY.toInt(), bubbleWidth, bubbleHeight, 15, 15)

        graphics.color = Color.WHITE
        graphics.fillRoundRect(bubbleX.toInt(), bubbleY.toInt(), bubbleWidth, bubbleHeight, 15, 15)

        val triangleX = intArrayOf(parent.x.toInt() + 10, parent.x.toInt() + 20, parent.x.toInt() + 15)
        val triangleY = intArrayOf(parent.y.toInt(), parent.y.toInt() - pointerHeight, parent.y.toInt() - pointerHeight)
        graphics.fillPolygon(triangleX, triangleY, 3)

        graphics.color = Color.BLACK
        val textX = bubbleX + widthPadding
        val textY = bubbleY + heightPadding + fontMetrics.ascent
        graphics.drawString(text, textX.toInt(), textY.toInt())
    }
}