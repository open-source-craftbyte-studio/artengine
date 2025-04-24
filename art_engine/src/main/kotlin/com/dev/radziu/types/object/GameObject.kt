package com.dev.radziu.types.`object`

import com.dev.radziu.managers.AnimationManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import java.awt.Font
import java.io.InputStream
import java.util.*

enum class GameObjectType {
    OBJECT,
    TEXT,
}

@Suppress("LeakingThis", "unused")
open class GameObject(
    val name: String,
    val assignedGameScene: GameScene,
) {
    val id: UUID = UUID.randomUUID()
    var type: GameObjectType = GameObjectType.OBJECT

    var enabled: Boolean = false
        private set

    val physics = Physics(this)
    val sprite = Sprite(this)
    var text = Text(this)

    var animation: AnimationManager = AnimationManager(this)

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

    open fun onEnterCollision(other: GameObject) {}
    open fun onCollision(other: GameObject) {}
    open fun onLeaveCollision(other: GameObject) {}

    open fun onMouseOver() {}
    open fun onMouseEnter() {}
    open fun onMouseLeave() {}

    fun updateMouse() {
        val adjustedMouseX = inputManager.mouseX + assignedGameScene.mainCamera.x
        val adjustedMouseY = inputManager.mouseY + assignedGameScene.mainCamera.y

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
        assignedGameScene.removeObject(this)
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

    fun getDistanceTo(gameObject: GameObject, offsetX: Double = 0.0, offsetY: Double = 0.0): Double {
        val thisCenterX = this.x + offsetX + this.width / 2
        val thisCenterY = this.y + offsetY + this.height / 2
        val playerCenterX = gameObject.x + gameObject.width / 2
        val playerCenterY = gameObject.y + gameObject.height / 2

        val dx = playerCenterX - thisCenterX
        val dy = playerCenterY - thisCenterY
        return kotlin.math.sqrt(dx * dx + dy * dy)
    }

    fun loadFont(fontPath: String, style: Int, size: Int): Font {
        val inputStream: InputStream = this::class.java.getResourceAsStream(fontPath)
            ?: throw IllegalArgumentException("Font file not found at: $fontPath")
        return Font.createFont(Font.TRUETYPE_FONT, inputStream).deriveFont(style, size.toFloat())
    }
}