package com.gameEngineLib

class Lib {
    var window: GameWindow = GameWindow()

    init {
        val keyListener = KeyEventListener()

        window.contentPane.add(gameCanvas)
        keyListener.attachToComponent(gameCanvas)
        window.addWindowListener(object : java.awt.event.WindowAdapter() {
            override fun windowClosing(e: java.awt.event.WindowEvent?) {
                keyListener.detachFromComponent(gameCanvas)
            }
        })
    }

    fun start() {
        sceneManager = SceneManager()
        sceneManager?.scenes?.forEach({ scene -> scene.onInit() })
        window.runWindow()

        loop()
    }


    fun loop() {
        while (true) {
            sceneManager?.scenes?.forEach { scene -> scene.earlyUpdateScene() }
            sceneManager?.scenes?.forEach { scene -> scene.updateScene() }
            sceneManager?.scenes?.forEach { scene -> scene.lateUpdateScene() }

            KeyEventListener.clearPressedKeys()
            // TODO add checking for time colapsed
            window.refresh();
        }
    }
}
