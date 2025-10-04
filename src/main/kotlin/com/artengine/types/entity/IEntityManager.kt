package com.artengine.types.entity

import com.artengine.types.entity.impl.Entity
import java.util.UUID
import kotlin.reflect.KClass

interface IEntityManager {
    fun getEntities(): List<Entity>
    fun getEntityById(id: UUID): Entity?
    fun getEntityByName(name: String): Entity?
    fun <T : Entity> createEntity(name: String, clazz: KClass<T>, x: Double, y: Double, enable: Boolean = true): T
    fun removeEntity(entity: Entity)
    fun earlyUpdate()
    fun update()
    fun lateUpdate()
}