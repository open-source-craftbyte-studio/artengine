package com.artengine.shared

import com.artengine.types.entity.impl.Entity
import com.artengine.types.scene.impl.Scene
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.reflect.KClass

sealed class ItemConfig {
    data class EntityConfig(
        val name: String,
        val clazz: KClass<out Entity>,
        val x: Double = 0.0,
        val y: Double = 0.0,
        val enable: Boolean = true
    ) : ItemConfig()

    data class SoundConfig(val name: String, val filePath: String) : ItemConfig()
    data class CameraConfig(val name: String, val scene: Scene) : ItemConfig()
    data class SceneConfig(val name: String) : ItemConfig()
}

interface Manager<T> {
    val items: ConcurrentLinkedQueue<T>
    var sortedItems: List<T>

    fun getSnapshotOfItems(): List<T> = sortedItems.toList()

    fun getItemByID(id: UUID): T? = items.find { item -> (item as Object).getID() == id }

    fun getItemByName(name: String): T? = items.find { item -> (item as Object).getName() == name }

    fun <T> createItem(config: ItemConfig): T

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