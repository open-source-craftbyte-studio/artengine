package com.artengine.types.entity.impl

import com.artengine.Engine
import com.artengine.shared.CreateItemConfig
import com.artengine.shared.Manager
import com.artengine.types.entity.IEntityManager
import com.artengine.types.scene.impl.Scene
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.reflect.full.primaryConstructor

@Suppress("unused")
class EntityManager(
    val engine: Engine,
    val assignedScene: Scene
): Manager<Entity>, IEntityManager {
    override var items: ConcurrentLinkedQueue<Entity> = ConcurrentLinkedQueue()
    override var sortedItems: List<Entity> = emptyList()

    @Suppress("UNCHECKED_CAST")
    override fun <T> createItem(config: CreateItemConfig): T {
        if (config !is CreateItemConfig.Entity) throw IllegalArgumentException("Unsupported config type")

        val constructor = config.clazz.primaryConstructor ?: throw IllegalArgumentException("Can't create object: ${config.name}")

        val item = constructor.call(config.name, engine, assignedScene)
        item.setPosition(config.x, config.y)
        if (config.enable) item.enable()

        addItem(item)
        return item as T
    }

    override fun earlyUpdate() {
        items.forEach { entity -> if (entity.isEnabled()) entity.earlyUpdate() }
        items.forEach { if (it.isEnabled()) it.getPhysics().updateCollisions(items) }
        items.forEach { if (it.isEnabled()) it.getPhysics().updatePhysics() }
        items.forEach { if (it.isEnabled()) it.getAnimationManager().updateAnimation() }
        items.forEach { if (it.isEnabled()) it.updateMouse() }
    }

    override fun update() {
        items.forEach { entity -> if (entity.isEnabled()) entity.update() }
    }

    override fun lateUpdate() {
        items.forEach { gameObject -> if (gameObject.isEnabled()) gameObject.lateUpdate() }
    }
}