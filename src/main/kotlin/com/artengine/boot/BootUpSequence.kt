package com.artengine.boot

import com.artengine.Engine
import com.artengine.config.config

class BootUpSequence(val engine: Engine) {
    val splashScreenScene = SplashScreenScene(engine)

    fun init() {
        splashScreenScene.onInit()
        splashScreenScene.setIsInitialized(true)
        engine.sceneManager.addItem(splashScreenScene)
    }

    fun run (onComplete: () -> Unit) {
        splashScreenScene.playMusic()
        while (config.boot.introLength >= splashScreenScene.currentFrame) {
            engine.window.repaintCanvas()
            engine.sceneManager.update()
            Thread.sleep(1)
            splashScreenScene.currentFrame++
        }

        onComplete.invoke()

        splashScreenScene.getMainCamera().disable()
        splashScreenScene.disable()
        engine.sceneManager.removeItem(splashScreenScene)
    }
}