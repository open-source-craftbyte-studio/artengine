package com.dev.radziu.lib.graphics

import com.dev.radziu.lib.managers.cameraManager
import java.awt.*
import javax.imageio.ImageIO
import javax.swing.*
import kotlin.collections.forEach

var gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)

        cameraManager.gameCameras.forEach { camera ->
            camera.gameScene.takeIf { camera.enabled && it.enabled }?.let { scene ->
                graphics.color = scene.backgroundColor
                graphics.fillRect(0, 0, width, height)

                scene.backgroundImage?.let { backgroundImageFile ->
                    val backgroundImage = ImageIO.read(javaClass.getResource(backgroundImageFile))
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

                scene.gameObjects
                    .sortedBy { it.sprite.zIndex }
                    .forEach { gameObject ->
                        if (gameObject.enabled) {
                            graphics.translate(-camera.x, -camera.y)
                            gameObject.sprite.draw(graphics)
                            graphics.translate(camera.x, camera.y)
                        }
                    }
            }
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(800, 600)
    }
}