package com.artengine

import com.artengine.boot.Intro
import com.artengine.boot.MainLoop
import com.artengine.render.Window
import com.artengine.types.scene.impl.SceneManager
import com.artengine.types.sound.impl.SoundManager
import com.artengine.types.camera.impl.CameraManager
import com.artengine.types.event.impl.EventManager
import com.artengine.types.input.InputManager
import com.artengine.types.misc.impl.Utils
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.thread
import kotlin.system.exitProcess

val artEngine = Engine()

@Suppress("unused")
class Engine: IEngine {
    val window = Window(this)
    val utils = Utils(this)

    val cameraManager = CameraManager()
    val sceneManager = SceneManager(this)
    val soundManager = SoundManager()
    val eventManager = EventManager()
    val inputManager = InputManager()

    private val mainLoop = MainLoop(this)
    private val intro = Intro(this)

    override fun run(sceneName: String) {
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

        mainLoop.run()
    }

    override fun stop() {
        exitProcess(0)
    }

    override fun setTargetFPS(fps: Long) {
        mainLoop.frameTimeNs = 1_000_000_000 / fps
    }

    override fun getCurrentFPS(): Int = mainLoop.fps

    override fun getDeltaTime(): Double = mainLoop.realDeltaTime
}