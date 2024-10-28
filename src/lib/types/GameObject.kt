package lib.types

import java.awt.*
import java.awt.image.BufferedImage
import java.io.File
import java.util.*
import javax.imageio.ImageIO

open class GameObject(name: String) {
    @Suppress("unused")
    private var id: UUID = UUID.randomUUID()
    private var enabled: Boolean = false

    var name: String = ""
        private set

    private var assignedGameScene: GameScene? = null

    var x: Double = 0.0
    var y: Double = 0.0

    private var sprite: BufferedImage? = null
    private var width: Int = 0
    private var height: Int = 0
    var zIndex: Int = 0

    private val previousCollisions = mutableSetOf<GameObject>()

    init {
        this.name = name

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

    private fun isColliding(other: GameObject): Boolean {
        return x < other.x + other.width &&
            x + width > other.x &&
            y < other.y + other.height &&
            y + height > other.y
    }

    fun updateCollisions(gameObjects: List<GameObject>) {
        val currentCollisions = mutableSetOf<GameObject>()

        for (other in gameObjects) {
            if (other != this && isColliding(other)) {
                if (!previousCollisions.contains(other)) {
                    onEnterCollision(other)
                }
                onCollision(other)
                currentCollisions.add(other)
            }
        }

        for (previous in previousCollisions) {
            if (!currentCollisions.contains(previous)) {
                onLeaveCollision(previous)
            }
        }

        previousCollisions.clear()
        previousCollisions.addAll(currentCollisions)
    }

    fun setSprite(path: String, width: Int, height: Int, zIndex: Int = 0) {
        try {
            sprite = ImageIO.read(File(path))
            this.width = width
            this.height = height
            this.zIndex = zIndex
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

     fun path(relativePath: String): String {
        val packagePath = this::class.java.`package`.name.replace('.', '/')
        return File("./src/$packagePath/$relativePath").absolutePath
    }

    fun draw(g: Graphics) {
        if (sprite == null) return
        g.drawImage(
            sprite,
            x.toInt(),
            y.toInt(),
            width,
            height,
            null,
        )
    }

    fun assignScene (gameScene: GameScene) {
        assignedGameScene = gameScene
    }

    fun isEnabled(): Boolean {
        return enabled
    }

    @Suppress("unused")
    fun setEnabled(enabled: Boolean) {
        this.enabled = enabled
    }

    @Suppress("unused")
    fun getId(): UUID {
        return id
    }
}