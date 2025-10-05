package com.artengine.types.scene.impl

import com.artengine.Engine
import com.artengine.shared.Object
import com.artengine.types.camera.impl.Camera
import com.artengine.types.entity.impl.Entity
import com.artengine.types.entity.impl.EntityManager
import com.artengine.types.scene.IScene
import java.awt.Color
import java.awt.image.BufferedImage
import java.util.UUID

@Suppress("unused")
open class Scene(
    private val name: String,
    private val engine: Engine
): Object, IScene {
    private val id: UUID = UUID.randomUUID()
    private var initialized = false
    private var enabled = false
    private var zIndex = 0

    private val mainCamera: Camera = Camera("$name MainCamera", this@Scene.engine, this)

    private var backgroundColor: Color = Color.BLACK
    private var backgroundImage: BufferedImage? = null

    var entities: EntityManager = EntityManager(this@Scene.engine, this)
        private set

    init {
        this@Scene.engine.cameraManager.addItem(mainCamera)
    }

    override fun getID(): UUID = id

    override fun getName(): String = name

    override fun getIndexPriority(): Int = zIndex

    override fun getScene(): Scene = this

    override fun isInitialized(): Boolean = initialized

    override fun setIsInitialized(value: Boolean) {
        initialized = value
    }

    override fun isEnabled(): Boolean = enabled

    override fun enable() {
        Thread {
            while (!initialized) { Thread.sleep(100) }
            onEnable()
            enabled = true
        }.start()
    }

    override fun disable() {
        enabled = false
        onDisable()
    }

    override fun getMainCamera(): Camera = mainCamera

    override fun setBackgroundColor(color: Color) {
        backgroundColor = color
    }

    override fun getBackgroundColor(): Color = backgroundColor

    override fun setBackgroundImage(image: BufferedImage?) {
        backgroundImage = image
    }

    override fun getBackgroundImage(): BufferedImage? = backgroundImage

    override fun getEntitiesSnapshot(): List<Entity> {
        return entities.getSnapshotOfItems()
    }

    open fun onInit() {}

    open fun onEnable() {}
    open fun onDisable() {}

    open fun earlyUpdate() {}
    open fun update() {}
    open fun lateUpdate() {}

    override fun earlyUpdateScene() {
        entities.earlyUpdate()
    }

    override fun updateScene() {
        entities.update()
    }

    override fun lateUpdateScene() {
        entities.lateUpdate()
    }
}