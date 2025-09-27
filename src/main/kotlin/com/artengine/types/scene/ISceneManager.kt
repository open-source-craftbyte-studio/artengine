package com.artengine.types.scene

import com.artengine.types.scene.impl.Scene
import java.util.UUID

/**
 * Manages the lifecycle and access to all game scenes.
 *
 * Implementations of this interface are responsible for storing,
 * retrieving, adding, removing, and updating scenes during
 * the game loop.
 *
 * A scene manager typically coordinates which scenes are
 * active and executes their update cycles.
 */
interface ISceneManager {
    /**
     * Initializes the scene manager with a given domain.
     *
     * The `domain` may represent a namespace or context
     * for loading scenes (e.g. from file storage, resource pack).
     *
     * @param domain The domain string to initialize the manager with.
     */
    fun init(domain: String)

    /**
     * Retrieves a scene by its name.
     *
     * @param name The name of the scene to search for.
     * @return The `Scene` instance matching the given name, or `null` if not found.
     */
    fun getSceneByName(name: String): Scene?

    /**
     * Retrieves a scene by its unique identifier.
     *
     * @param id The UUID of the scene to search for.
     * @return The `Scene` instance matching the given ID, or `null` if not found.
     */
    fun getSceneById(id: UUID): Scene?

    /**
     * Adds a new scene to the manager.
     *
     * @param scene The `Scene` instance to add.
     */
    fun addScene(scene: Scene)

    /**
     * Removes a scene from the manager by its unique identifier.
     *
     * If no scene exists with the given ID, this method should do nothing.
     *
     * @param id The UUID of the scene to remove.
     */
    fun removeSceneById(id: UUID)

    /**
     * Reloads a scene by its unique identifier.
     *
     * This method should reinitialize the scene, resetting its state
     * and reloading resources as needed.
     *
     * @param id The UUID of the scene to reload.
     */
    fun reloadScene(id: UUID)

    /**
     * Executes the early update phase for all managed scenes.
     *
     * Typically run before the main update phase.
     */
    fun earlyUpdate()

    /**
     * Executes the main update phase for all managed scenes.
     *
     * This is where most scene logic will be processed.
     */
    fun update()

    /**
     * Executes the late update phase for all managed scenes.
     *
     * Usually run after the main update to handle cleanup or
     * post-processing tasks.
     */
    fun lateUpdate()
}