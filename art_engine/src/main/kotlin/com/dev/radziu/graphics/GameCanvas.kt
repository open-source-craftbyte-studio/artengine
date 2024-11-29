package com.dev.radziu.graphics

import com.dev.radziu.game
import com.dev.radziu.managers.cameraManager
import com.dev.radziu.types.`object`.GameObjectType
import java.awt.*
import javax.imageio.ImageIO
import javax.swing.*
import kotlin.collections.forEach

var gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    var fpsCounter = false

    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)
        graphics as Graphics2D

        cameraManager.gameCameras.forEach { camera ->
            camera.gameScene.takeIf { camera.enabled && it.enabled }?.let { scene ->
                graphics.color = scene.backgroundColor
                graphics.fillRect(0, 0, width, height)

                scene.backgroundImage?.let { backgroundImageFile ->
                    var backgroundImage = try {
                        ImageIO.read(javaClass.getResource(backgroundImageFile))
                    } catch (e : Exception) {
                        throw error("When trying to load background image: \"$backgroundImageFile\" error has occurred: ${e.message}")
                    }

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
                    .sortedBy { gameObject ->
                        if (gameObject.type == GameObjectType.OBJECT) gameObject.sprite.zIndex else gameObject.text.zIndex
                    }
                    .forEach { gameObject ->
                        if (gameObject.enabled) {
                            graphics.translate(-camera.x, -camera.y)
                            val originalComposite = graphics.composite

                            if (gameObject.type == GameObjectType.OBJECT) {
                                graphics.composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, gameObject.sprite.opacity)
                                gameObject.sprite.draw(graphics)
                            } else {
                                graphics.composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, gameObject.text.opacity)
                                gameObject.text.draw(graphics)
                            }

                            graphics.composite = originalComposite
                            graphics.translate(camera.x, camera.y)
                        }
                    }
            }
        }

        if (fpsCounter) {
            val counterDisplay = graphics
            counterDisplay.color = Color.RED
            counterDisplay.stroke = BasicStroke(2f)
            counterDisplay.font = Font("Arial", Font.BOLD, 16)
            var fps = (1.0f / game.deltaTime).toInt()
            counterDisplay.drawString("FPS: $fps", 10, 20)
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(800, 600)
    }

    fun setNewCursor(newCursor:  Cursor) {
        try {
            cursor = newCursor
        } catch (e: Exception) {
            e.printStackTrace()
            println("Error occurred while setting cursor: ${e.message}.")
        }
    }
}