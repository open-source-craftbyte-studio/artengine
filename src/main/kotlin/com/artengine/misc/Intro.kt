package com.artengine.misc

import com.artengine.graphics.gameCanvas
import com.artengine.managers.SoundManager
import com.artengine.managers.sceneManager

class Intro {
    val scene = IntroScene()
    val soundManager = SoundManager()
    val introSound = soundManager.createSound("intro", "/sounds/intro.wav")

    fun init() {
        scene.onInit()
        scene.flagInitializationDone()
        sceneManager.gameScenes.add(scene)
    }

    fun run (onComplete: () -> Unit) {
        introSound.playOneShot(1f)
        while (6000 >= scene.current) {
            gameCanvas.repaint()
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.update() }
            sceneManager.gameScenes.forEach { scene -> if (scene.enabled) scene.updateScene() }
            Thread.sleep(1)
            scene.current++
        }

        onComplete.invoke()

        scene.mainCamera.disable()
        scene.disable()
        sceneManager.removeSceneByUUID(scene.id)
    }
}