package com.artengine.boot

import com.artengine.Engine
import com.artengine.types.scene.impl.Scene

class Intro(val game: Engine) : Scene("IntroScene", game) {
    val scene = IntroScene(game)
    val introSound = game.soundManager.createSound("intro", "/sounds/intro.wav")

    fun init() {
        scene.onInit()
        scene.setIsInitialized(true)
        game.sceneManager.addScene(scene)
    }

    fun run (onComplete: () -> Unit) {
        introSound.playOneShot(1f)
        while (6000 >= scene.current) {
            game.window.canvas.repaint()
            game.sceneManager.update()
            Thread.sleep(1)
            scene.current++
        }

        onComplete.invoke()

        scene.getMainCamera().disable()
        scene.disable()
        game.sceneManager.removeSceneById(scene.getId())
    }
}