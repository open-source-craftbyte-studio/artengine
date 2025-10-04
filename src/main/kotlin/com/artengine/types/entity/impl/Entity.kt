package com.artengine.types.entity.impl

import com.artengine.Engine
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.IEntity
import com.artengine.types.scene.impl.Scene
import java.util.UUID
import kotlin.math.sqrt

@Suppress("LeakingThis", "unused")
open class Entity(
    val engine: Engine,
    val name: String,
    val assignedGameScene: Scene,
): IEntity {
    val id: UUID = UUID.randomUUID()
    var type: EntityType = EntityType.OBJECT

    var enabled: Boolean = false
        private set

    val entityPhysics = EntityPhysics(engine, this)
    val sprite = EntitySprite(this)
    var text = Text(this)

    var animation: EntityAnimationManager = EntityAnimationManager(this)

    var isMouseOver: Boolean = false
    var x: Double = 0.0
    var y: Double = 0.0
    var width: Int = 0
    var height: Int = 0

    init {
        onInit()
    }

    open fun onInit() {}
    open fun onDestroy() {}

    open fun onEnable() {}
    open fun onDisable() {}

    open fun earlyUpdate() {}
    open fun update() {}
    open fun lateUpdate() {}

    open fun onEnterCollision(other: Entity) {}
    open fun onCollision(other: Entity) {}
    open fun onLeaveCollision(other: Entity) {}

    open fun onMouseOver() {}
    open fun onMouseEnter() {}
    open fun onMouseLeave() {}

    fun updateMouse() {
        val cameraCords = assignedGameScene.getMainCamera().getCoordinates()
        val adjustedMouseX = engine.inputManager.mouseX + cameraCords.first
        val adjustedMouseY = engine.inputManager.mouseY + cameraCords.second

        val mouseIsInside =
            adjustedMouseX >= x && adjustedMouseX <= x + width
                    && adjustedMouseY >= y && adjustedMouseY <= y + height

        if (mouseIsInside) {
            if (!isMouseOver) {
                onMouseEnter()
                isMouseOver = true
            }
            onMouseOver()
        } else if (isMouseOver) {
            onMouseLeave()
            isMouseOver = false
        }
    }

    fun isEnabled(): Boolean {
        return enabled
    }

    fun enable() {
        enabled = true
        onEnable()
    }

    fun disable() {
        onMouseLeave()
        isMouseOver = false
        enabled = false
        onDisable()
    }

    fun destroy() {
        onMouseLeave()
        isMouseOver = false
        enabled = false
        onDestroy()
        assignedGameScene.entities.removeEntity(this)
    }

    fun setAtCenterOfPoint(xAxis: Double, yAxis: Double) {
        x = xAxis - this.width / 2.0
        y = yAxis - this.height / 2.0
    }

    fun setAtTopOfPoint(xAxis: Double, yAxis: Double) {
        x = xAxis - this.width / 2.0
        y = yAxis - this.height
    }

    fun setAtBottomOfPoint(xAxis: Double, yAxis: Double) {
        x = xAxis - this.width / 2.0
        y = yAxis
    }

    fun setAtLeftOfPoint(xAxis: Double, yAxis: Double) {
        x = xAxis- this.width
        y = yAxis - this.height / 2.0
    }

    fun setAtRightOfPoint(xAxis: Double, yAxis: Double) {
        x = xAxis
        y = yAxis - this.height / 2.0
    }

    fun setAtTopLeftCorner(xAxis: Double, yAxis: Double) {
        x = xAxis- this.width
        y = yAxis - this.height
    }

    fun setAtTopRightCorner(xAxis: Double, yAxis: Double) {
        x = xAxis
        y = yAxis  - this.height
    }

    fun setAtBottomLeftCorner(xAxis: Double, yAxis: Double) {
        x = xAxis - this.width
        y = yAxis
    }

    fun setAtBottomRightCorner(xAxis: Double, yAxis: Double) {
        x = xAxis
        y = yAxis
    }

    fun getDistanceTo(entity: Entity, offsetX: Double = 0.0, offsetY: Double = 0.0): Double {
        val thisCenterX = this.x + offsetX + this.width / 2
        val thisCenterY = this.y + offsetY + this.height / 2
        val playerCenterX = entity.x + entity.width / 2
        val playerCenterY = entity.y + entity.height / 2

        val dx = playerCenterX - thisCenterX
        val dy = playerCenterY - thisCenterY
        return sqrt(dx * dx + dy * dy)
    }
}