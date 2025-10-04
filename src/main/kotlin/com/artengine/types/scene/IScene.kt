package com.artengine.types.scene

import com.artengine.types.camera.impl.Camera
import com.artengine.types.entity.impl.Entity
import java.awt.Color
import java.awt.image.BufferedImage
import java.util.UUID

/**
 * Represents a game scene containing entities, cameras, and visual settings.
 *
 * Implementations of this interface are responsible for managing scene state,
 * lifecycle, rendering background, and updating contained entities.
 *
 * The scene may contain logic for enabling/disabling, initialization state,
 * and running update cycles (`earlyUpdate`, `update`, `lateUpdate`).
 */
interface IScene {
    /**
     * Retrieves the unique identifier of this scene.
     *
     * @return The `UUID` representing this scene's identity.
     */
    fun getId(): UUID

    /**
     * Retrieves the name assigned to this scene.
     *
     * @return A human-readable name for the scene.
     */
    fun getName(): String

    /**
     * Checks whether the scene has completed initialization.
     *
     * @return `true` if the scene is initialized, `false` otherwise.
     */
    fun isInitialized(): Boolean

    /**
     * Sets the initialization state for the scene.
     *
     * @param value `true` if initialization is complete, `false` otherwise.
     */
    fun setIsInitialized(value: Boolean)

    /**
     * Enables the scene, allowing it to be updated and rendered.
     */
    fun enable()

    /**
     * Disables the scene, preventing updates and rendering.
     */
    fun disable()

    /**
     * Checks whether the scene is currently enabled.
     *
     * @return `true` if the scene is enabled, `false` otherwise.
     */
    fun isEnabled(): Boolean

    /**
     * Retrieves the primary camera used for rendering this scene.
     *
     * @return The main `Camera` instance for the scene.
     */
    fun getMainCamera(): Camera

    /**
     * Sets the background color for this scene.
     *
     * @param color The `Color` instance representing the background.
     */
    fun setBackgroundColor(color: Color)

    /**
     * Retrieves the background color of the scene.
     *
     * @return The `Color` used as the scene's background.
     */
    fun getBackgroundColor(): Color

    /**
     * Sets the background image for the scene.
     *
     * Passing `null` will remove the currently set background image.
     *
     * @param image The `BufferedImage` to use as background, or `null` to clear it.
     */
    fun setBackgroundImage(image: BufferedImage?)

    /**
     * Retrieves the background image of the scene.
     *
     * @return The `BufferedImage` used as background, or `null` if none is set.
     */
    fun getBackgroundImage(): BufferedImage?

    /**
     * Retrieves a snapshot of all entities currently contained in the scene.
     *
     * This should return an immutable copy to avoid concurrent modification issues.
     *
     * @return A list of `Entity` objects present in the scene.
     */
    fun getEntitiesSnapshot(): List<Entity>

    /**
     * Executes the early update phase for the scene.
     *
     * This method runs before the main update and can be used for logic
     * that should happen before entity updates, such as input handling.
     */
    fun earlyUpdateScene()

    /**
     * Executes the main update phase for the scene.
     *
     * This is typically where game logic and entity behavior updates occur.
     */
    fun updateScene()

    /**
     * Executes the late update phase for the scene.
     *
     * This runs after the main update and is commonly used for logic
     * that depends on all entities having completed their updates,
     * such as cleanup or post-processing.
     */
    fun lateUpdateScene()
}