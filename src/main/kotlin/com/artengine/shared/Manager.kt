package com.artengine.shared

import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.reflect.KClass

sealed class CreateItemConfig {
    data class Entity(
        val name: String,
        val clazz: KClass<out com.artengine.types.entity.impl.Entity>,
        val x: Double = 0.0,
        val y: Double = 0.0,
        val enable: Boolean = true
    ) : CreateItemConfig()

    data class Sound(val name: String, val filePath: String) : CreateItemConfig()
    data class Camera(val name: String, val scene: com.artengine.types.scene.impl.Scene) : CreateItemConfig()
    data class Scene(val name: String) : CreateItemConfig()
}

interface Manager<T> {
    val items: ConcurrentLinkedQueue<T>
    var sortedItems: List<T>

    fun getSnapshotOfItems(): List<T> = sortedItems.toList()

    fun getItemByID(id: UUID): T? = items.find { item -> (item as Object).getID() == id }

    fun getItemByName(name: String): T? = items.find { item -> (item as Object).getName() == name }

    fun <T> createItem(config: CreateItemConfig): T

    fun addItem(item: T): Unit {
        items.add(item)
        sortItems()
    }

    fun removeItem(item: T): Unit {
        items.remove(item)
        sortItems()
    }

    fun sortItems() {
        sortedItems = items.sortedBy { item -> (item as Object).getIndexPriority() }
    }
}