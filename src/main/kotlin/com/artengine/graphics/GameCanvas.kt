package com.artengine.graphics

import com.artengine.*
import com.artengine.types.entity.GameObjectType
import java.awt.*
import javax.swing.*
import kotlin.collections.forEach

/**
 * Main rendering surface for the game that extends JPanel.
 *
 * This class handles all visual rendering for the game, including:
 * - Loading screen display when no cameras are available
 * - Background rendering with color and/or image
 * - Game object rendering with proper z-index ordering
 * - Camera-based view transformations
 * - Transparency/opacity handling for sprites and text
 * - FPS counter display
 *
 * @property gameWindow The parent game window that contains this canvas
 * @see JPanel
 */
class GameCanvas(val gameWindow: GameWindow) : JPanel() {
    /**
     * Main rendering method that paints the entire game scene.
     *
     * This method is automatically called by Swing's repaint system and handles:
     * 1. Black background clearing
     * 2. Loading screen display when no enabled cameras/scenes exist
     * 3. Background rendering (color and optional image)
     * 4. Game object rendering with z-index sorting
     * 5. Camera transformation application
     * 6. FPS counter display
     *
     * The rendering pipeline:
     * - Renders all enabled cameras and their scenes
     * - Applies camera translation for viewport movement
     * - Renders game objects in z-index order (background to foreground)
     * - Handles transparency through alpha compositing
     * - Restores graphics state after each camera
     *
     * @param graphics The Graphics context to render onto
     * @see Graphics2D
     * @see com.artengine.types.camera.ICamera
     */
    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)
        graphics as Graphics2D

        graphics.color = Color.BLACK
        graphics.fillRect(0, 0, width, height)

        val cameras = game.cameraManager.getCamerasSnapshot()

        if (cameras.isEmpty() || cameras.all { !it.isEnabled() || !it.getAssignedScene().enabled }) {
            graphics.color = Color.WHITE
            graphics.font = utils.loadFont("/fonts/PS2P.ttf", 0, 32)
            val loadingText = "Loading..."
            val metrics = graphics.getFontMetrics(graphics.font)
            val x = (width - metrics.stringWidth(loadingText)) / 2
            val y = (height - metrics.height) / 2 + metrics.ascent
            graphics.drawString(loadingText, x, y)
            return
        }

        cameras.forEach { camera ->
            camera.getAssignedScene().takeIf { camera.isEnabled() && it.enabled }?.let { scene ->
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


                var cameraCords = camera.getCoordinates()
                graphics.translate(-cameraCords.first, -cameraCords.second)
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
                cameraCords = camera.getCoordinates()
                graphics.translate(cameraCords.first, cameraCords.second)
            }
        }

        if (gameWindow.fpsCounter) {
            val counterDisplay = graphics
            counterDisplay.color = Color.WHITE
            counterDisplay.stroke = BasicStroke(2f)
            counterDisplay.font = utils.loadFont("/fonts/PS2P.ttf", 0, 16)
            counterDisplay.drawString("${game.getCurrentFPS()} FPS", 30, 40)
        }
    }

    /**
     * Returns the preferred size of this canvas based on the parent window dimensions.
     *
     * This method is used by layout managers to determine the optimal size
     * for this component during container layout.
     *
     * @return Dimension representing the preferred width and height of the canvas
     * @see Dimension
     * @see JPanel.getPreferredSize
     */
    override fun getPreferredSize(): Dimension {
        return Dimension(gameWindow.windowWidth, gameWindow.windowHeight)
    }
}