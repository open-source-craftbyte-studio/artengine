package com.artengine.types.entity.impl

import com.artengine.Engine
import com.artengine.shared.Object
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.IEntity
import com.artengine.types.scene.impl.Scene
import java.util.UUID
import kotlin.math.sqrt

@Suppress("unused")
open class Entity(
    private val name: String,
    private val engine: Engine,
    private val assignedGameScene: Scene,
): Object, IEntity {
    private val id: UUID = UUID.randomUUID()
    private var type: EntityType = EntityType.OBJECT

    private var enabled: Boolean = false

    private val entityPhysics = EntityPhysics(engine, this)
    private val sprite = EntitySprite(this)
    private var text = Text(this)

    private var animationManager: EntityAnimationManager = EntityAnimationManager(this)

    private var isMouseOver: Boolean = false
    private var x: Int = 0
    private var y: Int = 0
    private var width: Int = 0
    private var height: Int = 0

    init {
        onInit()
    }

    override fun getID(): UUID = id
    override fun getName(): String = name
    override fun getIndexPriority(): Int = if (getType() == EntityType.OBJECT) getSprite().zIndex
        else getText().zIndex

    override fun getType(): EntityType = type
    override fun setType(type: EntityType) {
        this.type = type
    }

    override fun getScene(): Scene = assignedGameScene
    override fun getSprite(): EntitySprite = sprite
    override fun getText(): Text = text
    override fun getAnimationManager(): EntityAnimationManager = animationManager
    override fun getPhysics(): EntityPhysics = entityPhysics

    override fun getDimensions(): Pair<Int, Int> = Pair(width, height)
    override fun setDimensions(width: Int, height: Int) {
        this.width = width
        this.height = height
    }

    override fun getPosition(): Pair<Int, Int> = Pair(x, y)
    override fun setPosition(x: Int, y: Int) {
        this.x = x
        this.y = y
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

    override fun updateMouse() {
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

    override fun isEnabled(): Boolean = enabled

    override fun enable() {
        enabled = true
        onEnable()
    }

    override fun disable() {
        onMouseLeave()
        isMouseOver = false
        enabled = false
        onDisable()
    }

    override fun destroy() {
        onMouseLeave()
        isMouseOver = false
        enabled = false
        onDestroy()
        assignedGameScene.entities.removeItem(this)
    }

    override fun setAtCenterOfPoint(xAxis: Int, yAxis: Int) {
        x = xAxis - this.width / 2
        y = yAxis - this.height / 2
    }

    override fun setAtTopOfPoint(xAxis: Int, yAxis: Int) {
        x = xAxis - this.width / 2
        y = yAxis - this.height
    }

    override fun setAtBottomOfPoint(xAxis: Int, yAxis: Int) {
        x = xAxis - this.width / 2
        y = yAxis
    }

    override fun setAtLeftOfPoint(xAxis: Int, yAxis: Int) {
        x = xAxis- this.width
        y = yAxis - this.height / 2
    }

    override fun setAtRightOfPoint(xAxis: Int, yAxis: Int) {
        x = xAxis
        y = yAxis - this.height / 2
    }

    override fun setAtTopLeftCorner(xAxis: Int, yAxis: Int) {
        x = xAxis- this.width
        y = yAxis - this.height
    }

    override fun setAtTopRightCorner(xAxis: Int, yAxis: Int) {
        x = xAxis
        y = yAxis  - this.height
    }

    override fun setAtBottomLeftCorner(xAxis: Int, yAxis: Int) {
        x = xAxis - this.width
        y = yAxis
    }

    override fun setAtBottomRightCorner(xAxis: Int, yAxis: Int) {
        x = xAxis
        y = yAxis
    }

    override fun getDistanceTo(entity: Entity, offsetX: Int, offsetY: Int): Int {
        val thisCenterX = this.x + offsetX + this.width / 2
        val thisCenterY = this.y + offsetY + this.height / 2
        val playerCenterX = entity.x + entity.width / 2
        val playerCenterY = entity.y + entity.height / 2

        val dx = playerCenterX - thisCenterX
        val dy = playerCenterY - thisCenterY
        return sqrt((dx * dx + dy * dy).toDouble()).toInt()
    }
}