package com.artengine.types

import com.artengine.game
import com.artengine.managers.SoundManager
import com.artengine.types.camera.impl.Camera
import com.artengine.types.entity.GameObject
import java.awt.Color
import java.awt.image.BufferedImage
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue
import javax.imageio.ImageIO
import kotlin.reflect.KClass
import kotlin.reflect.full.primaryConstructor

@Suppress("LeakingThis", "unused")
open class GameScene(val name: String) {
    val id: UUID = UUID.randomUUID()
    var needSort = true
    var initialized = false
    var enabled: Boolean = false
        private set

    val mainCamera: Camera = Camera(this)

    var backgroundColor: Color = Color.BLACK
    var backgroundImage: BufferedImage? = null

    var gameObjects: ConcurrentLinkedQueue<GameObject> = ConcurrentLinkedQueue()
    var sortedGameObjects: List<GameObject> = emptyList()
    val soundManager = SoundManager()

    init {
        game.cameraManager.addGameCamera(mainCamera)
    }

    fun flagInitializationDone() {
        initialized = true
    }

    fun enable() {
        Thread {
            while (!initialized) {
                Thread.sleep(100)
            }
            onEnable()
            enabled = true
        }.start()
    }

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

    fun <T : GameObject> createObject(
        name: String,
        clazz: KClass<T>,
        x: Double = 0.0,
        y: Double = 0.0,
        enable: Boolean = true
    ): T {
        needSort = true
        val constructor = clazz.primaryConstructor
        if (constructor != null) {
            val gameObject = constructor.call(name, this)
            gameObject.x = x
            gameObject.y = y

            if (enable) gameObject.enable()

            gameObjects.add(gameObject)
            return gameObject
        } else {
            error("can't create object: $name")
        }
    }

    fun getGameObject(name: String): GameObject? {
        return gameObjects.find { it.name == name }
    }

    fun removeObject(gameObject: GameObject) {
        needSort = true
        gameObjects.remove(gameObject)
    }

    fun earlyUpdateScene() {
        gameObjects.forEach { gameObject ->
            if (gameObject.enabled) gameObject.earlyUpdate()
        }

        gameObjects.forEach { if (it.enabled) it.physics.updateCollisions(gameObjects) }
        gameObjects.forEach { if (it.enabled) it.physics.updatePhysics() }
        gameObjects.forEach { if (it.enabled) it.animation.updateAnimation() }
        gameObjects.forEach { if (it.enabled) it.updateMouse() }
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

    fun loadBackground(backgroundImageFile: String): BufferedImage {
        return ImageIO.read(javaClass.getResource(backgroundImageFile))
    }
}