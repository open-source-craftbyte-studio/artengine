package com.artengine.types.entity.impl

import com.artengine.Engine
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.IEntityManager
import com.artengine.types.scene.impl.Scene
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.reflect.KClass
import kotlin.reflect.full.primaryConstructor

@Suppress("unused")
class EntityManager(
    val engine: Engine,
    val assignedScene: Scene
): IEntityManager {
    private var entities: ConcurrentLinkedQueue<Entity> = ConcurrentLinkedQueue()
    private var sortedEntities: List<Entity> = emptyList()

    private fun sortEntities() {
        sortedEntities = entities.sortedBy { gameObject ->
            if (gameObject.type == EntityType.OBJECT) gameObject.sprite.zIndex else gameObject.text.zIndex
        }
    }

    override fun getEntities(): List<Entity> = sortedEntities

    override fun getEntityById(id: UUID): Entity? = entities.find { it.id == id }

    override fun getEntityByName(name: String): Entity? = entities.find { it.name == name }

    override fun <T : Entity> createEntity(name: String, clazz: KClass<T>, x: Double, y: Double, enable: Boolean): T {
        val constructor = clazz.primaryConstructor
        if (constructor != null) {
            val entity = constructor.call(engine, name, assignedScene)
            entity.x = x
            entity.y = y

            if (enable) entity.enable()

            entities.add(entity)
            sortEntities()
            return entity
        } else {
            error("can't create object: $name")
        }
    }

    override fun removeEntity(entity: Entity) {
        entities.remove(entity)
        sortEntities()
    }

    override fun earlyUpdate() {
        entities.forEach { entity -> if (entity.enabled) entity.earlyUpdate() }
        entities.forEach { if (it.enabled) it.entityPhysics.updateCollisions(entities) }
        entities.forEach { if (it.enabled) it.entityPhysics.updatePhysics() }
        entities.forEach { if (it.enabled) it.animation.updateAnimation() }
        entities.forEach { if (it.enabled) it.updateMouse() }
    }

    override fun update() {
        entities.forEach { entity -> if (entity.enabled) entity.update() }
    }

    override fun lateUpdate() {
        entities.forEach { gameObject -> if (gameObject.enabled) gameObject.lateUpdate() }
    }
}