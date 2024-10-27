package com.gameEngineLib

import java.awt.*
import javax.swing.*

var gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    var cameraOnScene: Scene? = null

    override fun paintComponent(g: Graphics) {
        super.paintComponent(g)

        sceneManager?.scenes?.forEach{ scene ->
            if (scene.enabled && cameraOnScene?.id == scene.id) {
                scene.gameObjects.forEach{ gameObject ->
                    if (gameObject.enabled) {
                        gameObject.draw(g)
                    }
                }
            }
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(800, 600)
    }
}