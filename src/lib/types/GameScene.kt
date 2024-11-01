package lib.types

import lib.managers.SoundManager
import lib.managers.cameraManager
import lib.types.`object`.GameObject
import lib.utils.Utils
import java.awt.Color
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue

open class GameScene(name: String): Utils {
    private val id: UUID = UUID.randomUUID()
    private var enabled: Boolean = false
    var initialized = false

    var name: String = ""
        private set

    var mainCamera: GameCamera? = null
        private set

    val gameObjects: ConcurrentLinkedQueue<GameObject> = ConcurrentLinkedQueue()

    var backgroundColor: Color? = Color.WHITE
        private set
    var backgroundImage: String? = null
        private set

    val soundManger = SoundManager()


    init {
        this.name = name
        this.enabled = enabled

        @Suppress("LeakingThis")
        mainCamera = GameCamera(this)
        cameraManager.addGameCamera(mainCamera!!)
    }

    fun addObject(gameObject: GameObject) {
        gameObjects.add(gameObject)
    }

    fun removeObject(gameObject: GameObject) {
        gameObjects.remove(gameObject)
    }

    fun enable() {
        Thread {
            while (!initialized) {
                Thread.sleep(100)
            }
            enabled = true
            onEnable()
        }.start()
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
        gameObjects.forEach { gameObject ->
            if (gameObject.enabled) {
                gameObject.earlyUpdate()
            }
        }

        gameObjects.forEach { it.physics.updateCollisions(gameObjects) }
        gameObjects.forEach { it.physics.updatePhysics() }
        gameObjects.forEach { it.animation.updateAnimation() }
        gameObjects.forEach { it.updateMouse() }
    }

    fun updateScene() {
        gameObjects.forEach { gameObject ->
            if (gameObject.enabled) {
                gameObject.update()
            }
        }
    }

    fun lateUpdateScene() {
        gameObjects.forEach { gameObject ->
            if (gameObject.enabled) {
                gameObject.lateUpdate()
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