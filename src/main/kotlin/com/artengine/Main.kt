package com.artengine

import com.artengine.boot.impl.BootUpSequence
import com.artengine.boot.impl.MainLoop
import com.artengine.render.impl.Window
import com.artengine.types.scene.impl.SceneManager
import com.artengine.types.sound.impl.SoundManager
import com.artengine.types.camera.impl.CameraManager
import com.artengine.types.event.impl.EventManager
import com.artengine.types.input.InputManager
import com.artengine.types.misc.EngineState
import com.artengine.types.misc.EngineStateChanged
import com.artengine.types.misc.impl.Utils
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.thread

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

    init {
        eventManager.emit(EngineStateChanged(engineState))
    }

    override fun getState(): EngineState = engineState

    override fun run(sceneName: String) {
        val domain = Throwable().stackTrace[1].className.substringBeforeLast('.')
        engineState = EngineState.BOOTING
        eventManager.emit(EngineStateChanged(engineState))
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
        eventManager.emit(EngineStateChanged(engineState))
        mainLoop.run()
    }

    override fun stop() {
        window.dispose()
        engineState = EngineState.STOPPED
        eventManager.emit(EngineStateChanged(engineState))
    }

    override fun setTargetFPS(fps: Int) {
        mainLoop.setTargetFPS(fps)
    }

    override fun getCurrentFPS(): Int = mainLoop.getCurrentFPS()

    override fun getDeltaTime(): Float = mainLoop.getDeltaTime()
}