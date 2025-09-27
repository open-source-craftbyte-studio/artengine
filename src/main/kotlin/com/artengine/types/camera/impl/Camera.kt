package com.artengine.types.camera.impl

import com.artengine.game
import com.artengine.types.GameScene
import com.artengine.types.camera.ICamera
import java.util.UUID

@Suppress("unused")
open class Camera(private val gameScene: GameScene): ICamera {
    private val id: UUID = UUID.randomUUID()
    private var enabled: Boolean = false
    private var x: Double = 0.0
    private var y: Double = 0.0

    override fun getId(): UUID {
        return id
    }

    override fun getAssignedScene(): GameScene {
        return gameScene
    }

    override fun enable() {
        enabled = true
    }

    override fun disable() {
        enabled = false
    }

    override fun isEnabled(): Boolean {
        return enabled
    }

    override fun updateCoordinates(moveBy: Pair<Double, Double>): Pair<Double, Double> {
        x += moveBy.first
        y += moveBy.second

        return Pair(x, y)
    }

    override fun setCoordinates(newCoordinates: Pair<Double, Double>): Pair<Double, Double> {
        x = newCoordinates.first
        y = newCoordinates.second

        return Pair(x,y)
    }

    override fun getCoordinates(): Pair<Double, Double>  {
        return Pair(x,y)
    }

    override fun getCenterPoint(): Pair<Double, Double> {
        val centerX = x + game.window.windowWidth / 2
        val centerY = y + game.window.windowHeight / 2

        return Pair(centerX, centerY)
    }

    override fun getLeftPosition(): Double {
        return x
    }

    override fun getRightPosition(): Double {
        return x + game.window.windowWidth
    }

    override fun getTopPosition(): Double {
        return y
    }

    override fun getBottomPosition(): Double {
        return y + game.window.windowHeight
    }
}