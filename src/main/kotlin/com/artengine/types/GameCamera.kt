package com.artengine.types

import com.artengine.game
import java.util.*

/**
 * Represents a camera within a game scene that defines the viewport and rendering perspective.
 *
 * The GameCamera class provides functionality for controlling what portion of a game scene
 * is visible on the screen. Each camera is associated with a specific [GameScene] and can be
 * positioned independently to create different views of the same scene.
 *
 * ## Key Features:
 * - Unique identification via UUID
 * - Enable/disable functionality for camera activation
 * - Position tracking with x and y coordinates
 * - Viewport boundary calculations
 * - Center point calculation for camera targeting
 *
 * @property gameScene The game scene that this camera is associated with
 * @property id Unique identifier for this camera instance
 * @property enabled Indicates whether this camera is currently active and rendering
 * @property x The x-coordinate position of the camera's top-left corner
 * @property y The y-coordinate position of the camera's top-left corner
 *
 * @see GameScene
 * @see UUID
 */
@Suppress("unused")
open class GameCamera(val gameScene: GameScene) {
    /**
     * Unique identifier for this camera instance.
     *
     * Generated automatically using UUID.randomUUID() to ensure uniqueness
     * across all camera instances in the game.
     */
    val id: UUID = UUID.randomUUID()

    /**
     * Controls whether this camera is active and should render its associated scene.
     *
     * When disabled, the camera will not render its scene even if the scene itself is enabled.
     * This allows for runtime camera switching and camera-specific activation logic.
     */
    var enabled: Boolean = false

    /**
     * The horizontal position of the camera's top-left corner in the game world.
     *
     * This value represents the x-coordinate in the game world that will appear
     * at the left edge of the screen when this camera is active.
     */
    var x: Int = 0

    /**
     * The vertical position of the camera's top-left corner in the game world.
     *
     * This value represents the y-coordinate in the game world that will appear
     * at the top edge of the screen when this camera is active.
     */

    var y: Int = 0

    /**
     * Activates the camera, allowing it to render its associated scene.
     *
     * When enabled, the camera will participate in rendering during the next
     * paint cycle if its associated [gameScene] is also enabled.
     *
     * @see disable
     * @see enabled
     */
    fun enable() {
        enabled = true
    }

    /**
     * Deactivates the camera, preventing it from rendering its associated scene.
     *
     * When disabled, the camera will be skipped during rendering even if its
     * associated [gameScene] is enabled.
     *
     * @see enable
     * @see enabled
     */
    fun disable() {
        enabled = false
    }

    /**
     * Calculates the center point of the camera's current viewport.
     *
     * The center point represents the exact middle of what the camera is currently
     * viewing, based on the camera's position and the window dimensions.
     *
     * @return A Pair containing the x and y coordinates of the center point
     *
     * @see getLeftPosition
     * @see getRightPosition
     * @see getTopPosition
     * @see getBottomPosition
     */
    fun getCenterPoint(): Pair<Double, Double> {
        val centerX = x + game.window.windowWidth / 2
        val centerY = y + game.window.windowHeight / 2

        return Pair(centerX.toDouble(), centerY.toDouble())
    }

    /**
     * Gets the left boundary position of the camera's viewport.
     *
     * This is equivalent to the camera's current x-position.
     *
     * @return The x-coordinate of the left edge of the camera's view
     *
     * @see getRightPosition
     * @see getCenterPoint
     */
    fun getLeftPosition(): Double {
        return x.toDouble()
    }

    /**
     * Gets the right boundary position of the camera's viewport.
     *
     * Calculated as the camera's x-position plus the window width.
     *
     * @return The x-coordinate of the right edge of the camera's view
     *
     * @see getLeftPosition
     * @see getCenterPoint
     */
    fun getRightPosition(): Double {
        return (x + game.window.windowWidth).toDouble()
    }

    /**
     * Gets the top boundary position of the camera's viewport.
     *
     * This is equivalent to the camera's current y-position.
     *
     * @return The y-coordinate of the top edge of the camera's view
     *
     * @see getBottomPosition
     * @see getCenterPoint
     */
    fun getTopPosition(): Double {
        return y.toDouble()
    }

    /**
     * Gets the bottom boundary position of the camera's viewport.
     *
     * Calculated as the camera's y-position plus the window height.
     *
     * @return The y-coordinate of the bottom edge of the camera's view
     *
     * @see getTopPosition
     * @see getCenterPoint
     */
    fun getBottomPosition(): Double {
        return (y + game.window.windowHeight).toDouble()
    }
}