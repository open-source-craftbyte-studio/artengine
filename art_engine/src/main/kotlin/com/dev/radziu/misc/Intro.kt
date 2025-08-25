package com.dev.radziu.misc

import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.SoundManager
import com.dev.radziu.managers.sceneManager

class Intro {
    val scene = IntroScene()
    val soundManager = SoundManager()
    val introSound = soundManager.createSound("intro", "/intro.wav")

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