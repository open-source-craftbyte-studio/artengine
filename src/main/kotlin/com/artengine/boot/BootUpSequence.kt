package com.artengine.boot

import com.artengine.Engine

class BootUpSequence(val engine: Engine) {
    val splashScreenScene = SplashScreenScene(engine)

    fun init() {
        splashScreenScene.onInit()
        splashScreenScene.setIsInitialized(true)
        engine.sceneManager.addItem(splashScreenScene)
    }

    fun run (onComplete: () -> Unit) {
        splashScreenScene.playMusic()
        while (6000 >= splashScreenScene.current) {
            engine.window.canvas.repaint()
            engine.sceneManager.update()
            Thread.sleep(1)
            splashScreenScene.current++
        }

        onComplete.invoke()

        splashScreenScene.getMainCamera().disable()
        splashScreenScene.disable()
        engine.sceneManager.removeItem(splashScreenScene)
    }
}