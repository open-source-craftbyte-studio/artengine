package lib.types

import java.awt.*
import java.util.*

open class GameObject(
    name: String,
    var x: Double,
    var y: Double,
    private var width: Int,
    private var height: Int,
    private var color: Color = Color.RED
) {
    @Suppress("unused")
    var id: UUID = UUID.randomUUID()
        private set

    var enabled: Boolean = false
        private set

    private var name: String = ""
    private var assignedGameScene: GameScene? = null

    init {
        this.name = name

        @Suppress("LeakingThis")
        onInit()
    }

    open fun onInit() {}
    open fun onEnable() {}
    open fun onDisable() {}

    open fun earlyUpdate() {}
    open fun update() {}
    open fun lateUpdate() {}
    open fun onDestroy() {}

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

    fun assignScene (gameScene: GameScene) {
        assignedGameScene = gameScene
    }

    fun draw(g: Graphics) {
        g.color = color
        g.fillRect(x.toInt(), y.toInt(), width, height)
    }
}