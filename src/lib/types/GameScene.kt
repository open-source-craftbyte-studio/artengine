package lib.types

import lib.managers.cameraManager
import java.awt.Color
import java.io.File
import java.util.UUID

open class GameScene(name: String, enabled: Boolean = false, focusCamera: Boolean = false) {
    private val id: UUID = UUID.randomUUID()
    private var enabled: Boolean = false

    var name: String = ""
        private set

    var mainCamera: GameCamera? = null
        private set

    val gameObjects: MutableList<GameObject> = mutableListOf()

    var backgroundColor: Color? = Color.WHITE
        private set
    var backgroundImage: String? = null
        private set

    init {
        this.name = name
        this.enabled = enabled

        @Suppress("LeakingThis")
        mainCamera = GameCamera(this)
        cameraManager.addGameCamera(mainCamera!!)

        if (focusCamera) {
            mainCamera!!.enable()
        }
    }

    fun addObject(gameObject: GameObject) {
        gameObject.assignScene(this)
        gameObjects.add(gameObject)
    }

    fun removeObject(gameObject: GameObject) {
        gameObjects.remove(gameObject)
    }

    fun enable() {
        enabled = true
        onEnable()
    }

    @Suppress("unused")
    fun disable() {
        enabled = false
        onDisable()
    }

    open fun onInit() {}

    open fun onEnable() {}
    open fun onDisable() {}

    open fun earlyUpdate() {}
    open fun update() {}
    open fun lateUpdate() {}

    fun earlyUpdateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.isEnabled()) {
                    gameObject.earlyUpdate()
                }
            }
        }
    }

    fun updateScene() {
        gameObjects.forEach { it.updateCollisions(gameObjects) }

        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.isEnabled()) {
                    gameObject.update()
                }
            }
        }
    }

    fun lateUpdateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.isEnabled()) {
                    gameObject.lateUpdate()
                }
            }
        }
    }

    fun getId(): UUID {
        return id
    }

    fun isEnabled(): Boolean {
        return enabled
    }

    fun setBackgroundColor(color: Color) {
        backgroundColor = color
    }

    fun setBackgroundImage(path: String) {
        backgroundImage = path
    }

    fun path(relativePath: String): String {
        val packagePath = this::class.java.`package`.name.replace('.', '/')
        return File("./src/$packagePath/$relativePath").absolutePath
    }
}