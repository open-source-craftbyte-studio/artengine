package com.artengine.misc

import com.artengine.game
import com.artengine.types.sound.impl.SoundManager

class Intro {
    val scene = IntroScene()
    val soundManager = SoundManager()
    val introSound = soundManager.createSound("intro", "/sounds/intro.wav")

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