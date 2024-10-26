package com.gameEngineLib

class Lib() {
    var window: GameWindow = GameWindow()
    var obj = GameObject(100, 100, 50, 50)

    fun start() {
        window.runWindow()

        window.canvas.addGameObject(obj)
        loop()
    }

    fun loop() {
        while (true) {
            // TODO add checking for time colapsed
            obj.move(1,0)
            window.refresh();
        }
    }
}
