package com.dev.radziu.lib.types

import com.dev.radziu.lib.graphics.gameWindow
import java.util.*

@Suppress("unused")
open class GameCamera(val gameScene: GameScene) {
    val id: UUID = UUID.randomUUID()
    var enabled: Boolean = false

    var x: Int = 0
    var y: Int = 0

    fun enable() {
        enabled = true
    }

    fun disable() {
        enabled = false
    }

    fun getCenterPoint(): Pair<Double, Double> {
        val centerX = x + gameWindow.windowWidth / 2
        val centerY = y + gameWindow.windowHeight / 2

        return Pair(centerX.toDouble(), centerY.toDouble())
    }
}