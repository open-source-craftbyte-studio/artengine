package lib.types.`object`

import lib.managers.AnimationManager
import lib.managers.inputManager
import lib.types.GameScene
import lib.utils.Utils
import java.util.*

open class GameObject(val name: String, val assignedGameScene: GameScene) : Utils {
    val id: UUID = UUID.randomUUID()
    var enabled: Boolean = false
        private set

    val physics = Physics(this)
    val sprite = Sprite(this)
    var animation: AnimationManager = AnimationManager(this)

    private var isMouseOver: Boolean = false
    var x: Double = 0.0
    var y: Double = 0.0
    var width: Int = 0
    var height: Int = 0

    init {
        @Suppress("LeakingThis")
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
        var mouseX: Int = inputManager.mouseX
        var mouseY: Int = inputManager.mouseY
        var cameraX: Int = assignedGameScene.mainCamera?.x ?: 0
        var cameraY: Int = assignedGameScene.mainCamera?.y ?: 0

        val adjustedMouseX = mouseX + cameraX
        val adjustedMouseY = mouseY + cameraY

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

    @Suppress("unused")
    fun enable() {
        enabled = true
        onEnable()
    }

    @Suppress("unused")
    fun disable() {
        enabled = false
        onDisable()
    }

    @Suppress("unused")
    fun destroy() {
        enabled = false
        onDestroy()
        assignedGameScene?.removeObject(this)
    }
}