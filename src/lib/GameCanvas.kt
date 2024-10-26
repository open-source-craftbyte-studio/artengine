package com.gameEngineLib

import java.awt.*
import javax.swing.*

class GameCanvas : JPanel() {
    var gameObjects: MutableList<GameObject> = mutableListOf()

    override fun paintComponent(g: Graphics) {
        super.paintComponent(g)
            gameObjects.forEach {
                it.draw(g)
            }
    }

    fun addGameObject(gameObject: GameObject) {
        gameObjects.add(gameObject)
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(800, 600)
    }
}