package com.artengine.types.camera

import com.artengine.types.GameScene
import java.util.UUID

/**
 * Represents a camera in a 2D game engine responsible for defining the visible area of a scene.
 *
 * A camera determines which portion of the associated [GameScene] is rendered at any given time.
 * It can be moved, enabled, or disabled to control the player's or developer's view within the game world.
 *
 * Different cameras can be used to render various perspectives of the same scene, for example:
 * - A main gameplay camera
 * - A minimap camera
 * - A cinematic camera used for cutscenes
 */
interface ICamera {
    /**
     * Returns the unique identifier of this camera.
     *
     * Each camera in the game engine has a distinct [UUID] that can be used
     * to reference it internally, manage camera collections, or serialize
     * camera data.
     *
     * @return A [UUID] representing this camera's unique identifier
     */
    fun getId(): UUID

    /**
     * Returns the [GameScene] instance currently assigned to this camera.
     *
     * The assigned scene determines which elements will be visible when
     * the camera is active.
     *
     * @return The [GameScene] this camera is linked to
     */
    fun getAssignedScene(): GameScene

    /**
     * Activates the camera, allowing it to render its associated scene.
     *
     * When enabled, the camera will participate in rendering during the next
     * paint cycle if its associated [GameScene] is also enabled.
     *
     * @see disable
     */
    fun enable()

    /**
     * Deactivates the camera, preventing it from rendering its associated scene.
     *
     * When disabled, the camera will be skipped during rendering even if its
     * associated [GameScene] is enabled.
     *
     * @see enable
     */
    fun disable()

    /**
     * Checks whether the camera is currently enabled for rendering.
     *
     * When enabled, the camera will participate in the next render pass
     * if its assigned [GameScene] is also enabled.
     *
     * @return `true` if the camera is active, `false` otherwise
     *
     * @see enable
     * @see disable
     */
    fun isEnabled(): Boolean

    /**
     * Updates the camera's position by shifting its coordinates relative to the current location.
     *
     * This method moves the camera's viewport by the specified offset in the game world.
     * Positive values move the camera right and down, while negative values move it left and up.
     *
     * @param moveBy A `Pair<Double, Double>` representing the change in X and Y coordinates
     * @return The updated `Pair<Double, Double>` coordinates after repositioning
     *
     * @see setCoordinates
     * @see getCoordinates
     */
    fun updateCoordinates(moveBy: Pair<Double, Double>): Pair<Double, Double>

    /**
     * Sets the camera's position to the specified coordinates.
     *
     * This method repositions the camera's viewport in the game world,
     * replacing its previous coordinates with the given values.
     *
     * @param newCoordinates A `Pair<Double, Double>` representing the new X and Y position
     * @return The updated `Pair<Double, Double>` coordinates after repositioning
     *
     * @see updateCoordinates
     * @see getCoordinates
     */
    fun setCoordinates(newCoordinates: Pair<Double, Double>): Pair<Double, Double>

    /**
     * Returns the current world coordinates of the camera.
     *
     * The coordinates represent the top-left position of the camera's viewport
     * in the game world rather than on the screen.
     *
     * @return A `Pair<Double, Double>` representing the X and Y coordinates of the camera's position
     *
     * @see getCenterPoint
     * @see getLeftPosition
     * @see getTopPosition
     */
    fun getCoordinates(): Pair<Double, Double>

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
    fun getCenterPoint(): Pair<Double, Double>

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
    fun getLeftPosition(): Double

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
    fun getRightPosition(): Double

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
    fun getTopPosition(): Double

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
    fun getBottomPosition(): Double
}