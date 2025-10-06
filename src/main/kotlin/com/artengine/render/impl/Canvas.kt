package com.artengine.render.impl

import com.artengine.Engine
import com.artengine.types.entity.EntityType
import java.awt.AlphaComposite
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Dimension
import java.awt.Graphics
import java.awt.Graphics2D
import javax.swing.JPanel

class Canvas(
    val engine: Engine,
    val gameWindow: Window
) : JPanel() {
    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)
        graphics as Graphics2D

        graphics.color = Color.BLACK
        graphics.fillRect(0, 0, width, height)

        val cameras = engine.cameraManager.getSnapshotOfItems()
        if (cameras.isEmpty() || cameras.all { !it.isEnabled() || !it.getScene().isEnabled() }) {
            graphics.color = Color.WHITE
            graphics.font = engine.utils.loadFont("/fonts/PS2P.ttf", 0, 32.0)
            val loadingText = "Loading..."
            val metrics = graphics.getFontMetrics(graphics.font)
            val x = (width - metrics.stringWidth(loadingText)) / 2
            val y = (height - metrics.height) / 2 + metrics.ascent
            graphics.drawString(loadingText, x, y)
            return
        }

        cameras.forEach { camera ->
            camera.getScene().takeIf { camera.isEnabled() && it.isEnabled() }?.let { scene ->
                graphics.color = scene.getBackgroundColor()
                graphics.fillRect(0, 0, width, height)

                scene.getBackgroundImage()?.let { backgroundImage ->
                    val imgWidth = backgroundImage.width
                    val imgHeight = backgroundImage.height

                    val scale = maxOf(width.toDouble() / imgWidth, height.toDouble() / imgHeight)

                    val scaledWidth = (imgWidth * scale).toInt()
                    val scaledHeight = (imgHeight * scale).toInt()

                    val offsetX = (width - scaledWidth) / 2
                    val offsetY = (height - scaledHeight) / 2

                    graphics.drawImage(
                        backgroundImage,
                        offsetX, offsetY, offsetX + scaledWidth, offsetY + scaledHeight,
                        0, 0, imgWidth, imgHeight,
                        this
                    )
                }


                var cameraCords = camera.getCoordinates()
                graphics.translate(-cameraCords.first, -cameraCords.second)
                scene.getEntitiesSnapshot().forEach { entity ->
                        if (entity.isEnabled()) {
                            val originalComposite = graphics.composite
                            graphics.composite = AlphaComposite.getInstance(
                                AlphaComposite.SRC_OVER,
                                if (entity.getType() == EntityType.OBJECT) entity.getSprite().opacity else entity.getText().opacity
                            )

                            if (entity.getType() == EntityType.OBJECT) entity.getSprite().draw(graphics)
                            else entity.getText().draw(graphics)

                            graphics.composite = originalComposite
                        }
                    }
                cameraCords = camera.getCoordinates()
                graphics.translate(cameraCords.first, cameraCords.second)
            }
        }

        if (gameWindow.isFpsCounterEnabled()) {
            val counterDisplay = graphics
            counterDisplay.color = Color.WHITE
            counterDisplay.stroke = BasicStroke(2f)
            counterDisplay.font = engine.utils.loadFont("/fonts/PS2P.ttf", 0, 16.0)
            counterDisplay.drawString("${engine.getCurrentFPS()} FPS", 30, 40)
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(gameWindow.getDimensions().first.toInt(), gameWindow.getDimensions().second.toInt())
    }
}