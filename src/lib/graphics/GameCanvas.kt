package lib.graphics

import lib.managers.cameraManager
import java.awt.*
import java.io.File
import javax.imageio.ImageIO
import javax.swing.*

var gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)

        cameraManager.gameCameras.forEach { camera ->
            camera.getGameScene()?.takeIf { camera.getEnabled() && it.isEnabled() }?.let { scene ->
                graphics.color = scene.backgroundColor
                graphics.fillRect(0, 0, width, height)

                scene.backgroundImage?.let { backgroundImageFile ->
                    val backgroundImage = ImageIO.read(File(backgroundImageFile))
                    val imgWidth = backgroundImage.width
                    val imgHeight = backgroundImage.height

                    // Calculate the scale to cover the full canvas while preserving aspect ratio
                    val scale = maxOf(width.toDouble() / imgWidth, height.toDouble() / imgHeight)

                    // Calculate new image dimensions after scaling
                    val scaledWidth = (imgWidth * scale).toInt()
                    val scaledHeight = (imgHeight * scale).toInt()

                    // Calculate offsets to center the scaled image
                    val offsetX = (width - scaledWidth) / 2
                    val offsetY = (height - scaledHeight) / 2

                    // Draw the scaled and centered image
                    graphics.drawImage(
                        backgroundImage,
                        offsetX, offsetY, offsetX + scaledWidth, offsetY + scaledHeight,  // Destination area on canvas
                        0, 0, imgWidth, imgHeight,                                        // Source area on image
                        this
                    )
                }

                // Draw the game objects in this scene
                scene.gameObjects
                    .sortedBy { it.zIndex }
                    .forEach { gameObject ->
                        if (gameObject.isEnabled()) {
                            graphics.translate(-camera.x, -camera.y)
                            gameObject.draw(graphics)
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