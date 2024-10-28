package lib.types

import lib.managers.cameraManager
import java.util.UUID

open class GameScene(name: String, enabled: Boolean = false, focusCamera: Boolean = false) {
    val gameObjects: MutableList<GameObject> = mutableListOf()
    val id: UUID = UUID.randomUUID()
    var name: String = ""
    var enabled: Boolean = false
        private set

    var mainCamera: GameCamera? = null
        private set

    init {
        this.name = name
        this.enabled = enabled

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
}