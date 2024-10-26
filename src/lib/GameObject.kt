package com.gameEngineLib

import java.awt.*

class GameObject(var x: Int, var y: Int, var width: Int, var height: Int, var color: Color = Color.RED) {
    fun move(dx: Int, dy: Int) {
        x += dx
        y += dy
    }

    fun draw(g: Graphics) {
        g.color = color
        g.fillRect(x, y, width, height)
    }
}