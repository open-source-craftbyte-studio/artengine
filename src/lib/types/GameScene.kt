package lib.types

import lib.managers.cameraManager
import lib.types.`object`.GameObject
import lib.utils.Utils
import java.awt.Color
import java.util.UUID

open class GameScene(name: String, enabled: Boolean = false, focusCamera: Boolean = false): Utils {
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
        gameObject.assignedGameScene = this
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
                if (gameObject.enabled) {
                    gameObject.earlyUpdate()
                }
            }

            gameObjects.forEach { it.physics.updateCollisions(gameObjects) }
            gameObjects.forEach { it.physics.updatePhysics() }
            gameObjects.forEach { it.animation.updateAnimation() }
        }
    }

    fun updateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.enabled) {
                    gameObject.update()
                }
            }
        }
    }

    fun lateUpdateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.enabled) {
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
}