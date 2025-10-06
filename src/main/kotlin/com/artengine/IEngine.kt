package com.artengine

import com.artengine.types.misc.EngineState

/**
 * The core entry point of the game engine.
 *
 * The [Engine] class is responsible for managing the main game loop,
 * handling the application window and controlling frame rate.
 *
 * It provides utility methods to start, stop, and configure the game,
 * as well as to query runtime information such as the current FPS
 * and delta time.
 *
 * Typically, only one instance of [Engine] should exist
 * during the lifetime of a game application.
 */
interface IEngine {
    /**
     * TODO
     */
    fun getState(): EngineState

    /**
     * Starts the game loop and loads the initial scene.
     *
     * This method initializes the engine, begins execution of the main game loop,
     * and loads the scene specified by [sceneName] as the entry point of the game.
     *
     * @param sceneName The name of the first scene to load and run.
     */
    fun run(sceneName: String): Unit

    /**
     * Stops the game loop and terminates the application.
     *
     * This method immediately exits the process with a status code of `0`,
     * which indicates a normal termination.
     * Use this to cleanly stop the game when quitting is required.
     */
    fun stop(): Unit

    /**
     * Sets the target frames per second (FPS) for the game loop.
     *
     * The target FPS determines how often the game loop should update and render
     * per second. This value is used to calculate the duration of a single frame
     * in nanoseconds.
     *
     * @param fps The desired target frames per second.
     */
    fun setTargetFPS(fps: Long): Unit

    /**
     * Returns the current frames per second (FPS) measured by the game loop.
     *
     * This value represents the actual rendering and update performance
     * at the current moment.
     *
     * @return The current FPS as an integer value.
     */
    fun getCurrentFPS(): Int

    /**
     * Returns the time elapsed between the previous and the current frame.
     *
     * Commonly known as "delta time", this value is expressed in seconds.
     * It is used to ensure smooth animations and physics calculations that
     * are independent of the frame rate.
     *
     * @return The duration of the last frame in seconds.
     */
    fun getDeltaTime(): Double
}