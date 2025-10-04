package com.artengine.boot

import com.artengine.Engine
import com.artengine.types.scene.impl.Scene

class Intro(val engine: Engine) : Scene(engine,"IntroScene") {
    val scene = IntroScene(engine)
    val introSound = engine.soundManager.createSound("intro", "/sounds/intro.wav")

    fun init() {
        scene.onInit()
        scene.setIsInitialized(true)
        engine.sceneManager.addScene(scene)
    }

    fun run (onComplete: () -> Unit) {
        introSound.playOneShot(1f)
        while (6000 >= scene.current) {
            engine.window.canvas.repaint()
            engine.sceneManager.update()
            Thread.sleep(1)
            scene.current++
        }

        onComplete.invoke()

        scene.getMainCamera().disable()
        scene.disable()
        engine.sceneManager.removeSceneById(scene.getId())
    }
}