package com.dev.radziu.types

import com.dev.radziu.game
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
        val centerX = x + game.window.windowWidth / 2
        val centerY = y + game.window.windowHeight / 2

        return Pair(centerX.toDouble(), centerY.toDouble())
    }

    fun getLeftPosition(): Double {
        return x.toDouble()
    }

    fun getRightPosition(): Double {
        return (x + game.window.windowWidth).toDouble()
    }

    fun getTopPosition(): Double {
        return y.toDouble()
    }

    fun getBottomPosition(): Double {
        return (y + game.window.windowHeight).toDouble()
    }
}