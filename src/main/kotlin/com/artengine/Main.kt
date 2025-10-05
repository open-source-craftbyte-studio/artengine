package com.artengine

import com.artengine.boot.BootUpSequence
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

val artEngine = Engine()

enum class EngineState {
    STOPPED,
    BOOTING,
    RUNNING,
}

@Suppress("unused")
class Engine: IEngine {
    private var engineState = EngineState.STOPPED

    val window = Window(this)
    val utils = Utils(this)

    val cameraManager = CameraManager(this)
    val sceneManager = SceneManager(this)
    val soundManager = SoundManager()
    val eventManager = EventManager()
    val inputManager = InputManager()

    private val mainLoop = MainLoop(this)
    private val bootUpSequence = BootUpSequence(this)

    override fun getState(): EngineState = engineState

    override fun run(sceneName: String) {
        val domain = Throwable().stackTrace[1].className.substringBeforeLast('.')
        engineState = EngineState.BOOTING
        window.init()
        bootUpSequence.init()

        val initLatch = CountDownLatch(1)
        thread {
            sceneManager.init(domain)
            initLatch.countDown()
        }

        bootUpSequence.run {
            initLatch.await()
            val initScene = sceneManager.getItemByName(sceneName)
            initScene?.getMainCamera()?.enable()
            initScene?.enable()
        }

        engineState = EngineState.RUNNING
        mainLoop.run()
    }

    override fun stop() {
        window.dispose()
        engineState = EngineState.STOPPED
    }

    override fun setTargetFPS(fps: Long) {
        mainLoop.frameTimeNs = 1_000_000_000 / fps
    }

    override fun getCurrentFPS(): Int = mainLoop.fps

    override fun getDeltaTime(): Double = mainLoop.realDeltaTime
}