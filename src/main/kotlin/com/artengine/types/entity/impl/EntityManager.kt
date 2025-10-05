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
            if (gameObject.getType() == EntityType.OBJECT) gameObject.getSprite().zIndex else gameObject.getText().zIndex
        }
    }

    override fun getEntities(): List<Entity> = sortedEntities

    override fun getEntityById(id: UUID): Entity? = entities.find { it.getID() == id }

    override fun getEntityByName(name: String): Entity? = entities.find { it.getName() == name }

    override fun <T : Entity> createEntity(name: String, clazz: KClass<T>, x: Double, y: Double, enable: Boolean): T {
        val constructor = clazz.primaryConstructor
        if (constructor != null) {
            val entity = constructor.call(engine, name, assignedScene)
            entity.setPosition(x,y)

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
        entities.forEach { entity -> if (entity.isEnabled()) entity.earlyUpdate() }
        entities.forEach { if (it.isEnabled()) it.getPhysics().updateCollisions(entities) }
        entities.forEach { if (it.isEnabled()) it.getPhysics().updatePhysics() }
        entities.forEach { if (it.isEnabled()) it.getAnimationManager().updateAnimation() }
        entities.forEach { if (it.isEnabled()) it.updateMouse() }
    }

    override fun update() {
        entities.forEach { entity -> if (entity.isEnabled()) entity.update() }
    }

    override fun lateUpdate() {
        entities.forEach { gameObject -> if (gameObject.isEnabled()) gameObject.lateUpdate() }
    }
}