package com.artengine.types.scene

import com.artengine.types.scene.impl.Scene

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
     * Reloads a scene by its unique identifier.
     *
     * This method should reinitialize the scene, resetting its state
     * and reloading resources as needed.
     *
     * @param scene The scene to reload.
     */
    fun reloadScene(scene: Scene)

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