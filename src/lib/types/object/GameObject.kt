package lib.types.`object`

import lib.managers.AnimationManager
import lib.types.GameScene
import lib.utils.Utils
import java.util.*

open class GameObject(val name: String): Utils {
    val id: UUID = UUID.randomUUID()
    var enabled: Boolean = false
        private set

    var assignedGameScene: GameScene? = null

    val physics = Physics(this)
    val sprite = Sprite(this)
    var animation: AnimationManager = AnimationManager(this)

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
        onDestroy()
        assignedGameScene?.removeObject(this)
    }
}