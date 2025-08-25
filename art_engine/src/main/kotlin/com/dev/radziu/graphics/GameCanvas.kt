package com.dev.radziu.graphics

import com.dev.radziu.game
import com.dev.radziu.managers.cameraManager
import com.dev.radziu.types.`object`.GameObjectType
import java.awt.*
import javax.swing.*
import kotlin.collections.forEach

val gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    var fpsCounter = false

    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)
        graphics as Graphics2D

        graphics.color = Color.BLACK
        graphics.fillRect(0, 0, width, height)

        if (cameraManager.gameCameras.isEmpty() || cameraManager.gameCameras.all { !it.enabled || !it.gameScene.enabled }) {
            graphics.color = Color.WHITE
            graphics.font = Font("Arial", Font.BOLD, 32)
            val loadingText = "Loading..."
            val metrics = graphics.getFontMetrics(graphics.font)
            val x = (width - metrics.stringWidth(loadingText)) / 2
            val y = (height - metrics.height) / 2 + metrics.ascent
            graphics.drawString(loadingText, x, y)
            return
        }

        cameraManager.gameCameras.forEach { camera ->
            camera.gameScene.takeIf { camera.enabled && it.enabled }?.let { scene ->
                graphics.color = scene.backgroundColor
                graphics.fillRect(0, 0, width, height)

                scene.backgroundImage?.let { backgroundImage ->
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

                if (scene.needSort) {
                    scene.sortedGameObjects = scene.gameObjects
                        .sortedBy { gameObject ->
                            if (gameObject.type == GameObjectType.OBJECT) gameObject.sprite.zIndex else gameObject.text.zIndex
                        }
                    scene.needSort = false
                }

                graphics.translate(-camera.x, -camera.y)
                scene.sortedGameObjects.forEach { gameObject ->
                        if (gameObject.enabled) {
                            val originalComposite = graphics.composite
                            graphics.composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER,
                                if (gameObject.type == GameObjectType.OBJECT) gameObject.sprite.opacity else gameObject.text.opacity
                            )

                            if (gameObject.type == GameObjectType.OBJECT) gameObject.sprite.draw(graphics)
                            else gameObject.text.draw(graphics)

                            graphics.composite = originalComposite
                        }
                    }
                graphics.translate(camera.x, camera.y)
            }
        }

        if (fpsCounter) {
            val counterDisplay = graphics
            counterDisplay.color = Color.RED
            counterDisplay.stroke = BasicStroke(2f)
            counterDisplay.font = Font("Arial", Font.BOLD, 16)
            val fps = (1.0f / game.deltaTime).toInt()
            counterDisplay.drawString("FPS: $fps", 10, 20)
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(game.window.windowWidth, game.window.windowHeight)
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