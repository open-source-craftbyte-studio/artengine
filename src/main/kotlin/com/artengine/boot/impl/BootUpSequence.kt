package com.artengine.boot.impl

import com.artengine.Engine
import com.artengine.boot.IBootUpSequence
import com.artengine.scenes.SplashScreenScene
import com.artengine.config.config

class BootUpSequence(private val engine: Engine): IBootUpSequence {
    private val splashScreenScene = SplashScreenScene(engine)

    override fun init() {
        splashScreenScene.onInit()
        splashScreenScene.setIsInitialized(true)
        engine.sceneManager.addItem(splashScreenScene)
    }

    override fun run (onComplete: () -> Unit) {
        splashScreenScene.playMusic()
        while (config.boot.introLength >= splashScreenScene.getCurrentFrame()) {
            engine.window.repaintCanvas()
            engine.sceneManager.update()
            Thread.sleep(1)
            splashScreenScene.setCurrentFrame(splashScreenScene.getCurrentFrame() + 1)
        }

        onComplete.invoke()

        splashScreenScene.getMainCamera().disable()
        splashScreenScene.disable()
        engine.sceneManager.removeItem(splashScreenScene)
    }
}