package com.artengine

import com.artengine.graphics.GameWindow
import com.artengine.types.scene.impl.SceneManager
import com.artengine.types.sound.impl.SoundManager
import com.artengine.misc.*
import com.artengine.types.camera.impl.CameraManager
import com.artengine.types.event.impl.EventManager
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.thread
import kotlin.system.exitProcess

/**
 * Singleton instance of utility functions.
 *
 * This [Utils] instance provides a collection of helpful tools
 * and reusable functions throughout the application.
 *
 * Typically, only one instance is needed, so this variable
 * acts as a convenient singleton.
 */
val utils = Utils()

/**
 * Singleton instance of the game engine.
 *
 * This variable holds the primary [Engine] instance used to run the game.
 * It manages the main game loop, the application window, and frame updates.
 *
 * Use this instance to start, stop, or interact with the game.
 */
val game: Engine = Engine()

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
@Suppress("unused")
class Engine {
    private val loop = GameLoop()
    private val intro = Intro()

    /**
     * The main application window of the game.
     *
     * This is an instance of [GameWindow], which extends [javax.swing.JFrame].
     * It represents the primary rendering surface and the container
     * for the game’s visual output.
     */
    val window = GameWindow()

    val cameraManager = CameraManager()
    val sceneManager = SceneManager()
    val soundManager = SoundManager()
    val eventManager = EventManager()

    /**
     * Starts the game loop and loads the initial scene.
     *
     * This method initializes the engine, begins execution of the main game loop,
     * and loads the scene specified by [sceneName] as the entry point of the game.
     *
     * @param sceneName The name of the first scene to load and run.
     */
    fun run(sceneName: String) {
        val domain = Throwable().stackTrace[1].className.substringBeforeLast('.')
        window.init()
        intro.init()

        val initLatch = CountDownLatch(1)
        thread {
            sceneManager.init(domain)
            initLatch.countDown()
        }

        intro.run {
            initLatch.await()
            val initScene = sceneManager.getSceneByName(sceneName)
            initScene?.getMainCamera()?.enable()
            initScene?.enable()
        }

        loop.run()
    }

    /**
     * Stops the game loop and terminates the application.
     *
     * This method immediately exits the process with a status code of `0`,
     * which indicates a normal termination.
     * Use this to cleanly stop the game when quitting is required.
     */
    fun stop() {
        exitProcess(0)
    }

    /**
     * Sets the target frames per second (FPS) for the game loop.
     *
     * The target FPS determines how often the game loop should update and render
     * per second. This value is used to calculate the duration of a single frame
     * in nanoseconds.
     *
     * @param fps The desired target frames per second.
     */
    fun setTargetFPS(fps: Long) {
        loop.frameTimeNs = 1_000_000_000 / fps
    }

    /**
     * Returns the current frames per second (FPS) measured by the game loop.
     *
     * This value represents the actual rendering and update performance
     * at the current moment.
     *
     * @return The current FPS as an integer value.
     */
    fun getCurrentFPS(): Int {
        return loop.fps
    }

    /**
     * Returns the time elapsed between the previous and the current frame.
     *
     * Commonly known as "delta time", this value is expressed in seconds.
     * It is used to ensure smooth animations and physics calculations that
     * are independent of the frame rate.
     *
     * @return The duration of the last frame in seconds.
     */
    fun getDeltaTime(): Double {
        return loop.realDeltaTime
    }
}