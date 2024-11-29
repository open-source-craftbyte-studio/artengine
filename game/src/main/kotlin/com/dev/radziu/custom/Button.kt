package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.Text
import java.awt.Color
import java.awt.FontMetrics
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.geom.RoundRectangle2D

class Button(gameObject:  GameObject): Text(gameObject)  {
    var borderWidth: Int = 0
    var borderRadius: Int = 0
    var borderColor  = Color.BLACK
    var bgColor = Color.LIGHT_GRAY
    var textValue: String = ""
    var textColor: Color = Color.BLACK
    var fontSize: Int = 14
    var fontStyle: Int = 0

    override fun draw(graphic: Graphics) {
        val g2d = graphic as Graphics2D
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)

        g2d.color = bgColor
        if (bgColor.alpha > 0) {
            g2d.fill(
                RoundRectangle2D.Float(
                    parent.x.toFloat(),
                    parent.y.toFloat(),
                    parent.width.toFloat(),
                    parent.height.toFloat(),
                    borderRadius.toFloat(),
                    borderRadius.toFloat()
                )
            )
        }

        g2d.stroke = java.awt.BasicStroke(borderWidth.toFloat())
        g2d.color = borderColor
        g2d.draw(
            RoundRectangle2D.Float(
                parent.x.toFloat(),
                parent.y.toFloat(),
                parent.width.toFloat(),
                parent.height.toFloat(),
                borderRadius.toFloat(),
                borderRadius.toFloat()
            )
        )

        g2d.font = parent.loadFont("/fonts/VT.ttf", fontStyle, fontSize)
        val metrics: FontMetrics = g2d.getFontMetrics(g2d.font)
        val textX = parent.x + (parent.width - metrics.stringWidth(textValue)) / 2
        val textY = parent.y + (parent.height - metrics.height) / 2 + metrics.ascent
        g2d.color = textColor
        g2d.drawString(textValue, textX.toInt(), textY.toInt())
    }
}