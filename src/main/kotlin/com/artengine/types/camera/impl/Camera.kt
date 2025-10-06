package com.artengine.types.camera.impl

import com.artengine.Engine
import com.artengine.shared.Object
import com.artengine.types.camera.ICamera
import com.artengine.types.scene.impl.Scene
import java.util.UUID

@Suppress("unused")
open class Camera(
    private val name: String,
    private val engine: Engine,
    private val gameScene: Scene
): Object, ICamera {
    private val id: UUID = UUID.randomUUID()
    private var enabled: Boolean = false
    private var x: Double = 0.0
    private var y: Double = 0.0
    private var zIndex: Int = 0

    override fun getID(): UUID = id

    override fun getName(): String = name

    override fun getIndexPriority(): Int = zIndex

    override fun getScene(): Scene = gameScene

    override fun isEnabled(): Boolean = enabled

    override fun enable() {
        enabled = true
    }

    override fun disable() {
        enabled = false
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

    override fun getCoordinates(): Pair<Double, Double> = Pair(x,y)

    override fun getCenterPoint(): Pair<Double, Double>
        = Pair(x + engine.window.getDimensions().first / 2, y + engine.window.getDimensions().second / 2)

    override fun getLeftPosition(): Double = x

    override fun getRightPosition(): Double = x + engine.window.getDimensions().first

    override fun getTopPosition(): Double = y

    override fun getBottomPosition(): Double = y + engine.window.getDimensions().second
}