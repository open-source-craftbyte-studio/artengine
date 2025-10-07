package com.artengine.types.camera.impl

import com.artengine.Engine
import com.artengine.shared.CreateItemConfig
import com.artengine.shared.Manager
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("UNCHECKED_CAST")
class CameraManager(val engine: Engine): Manager<Camera> {
    override val items = ConcurrentLinkedQueue<Camera>()
    override var sortedItems: List<Camera> = emptyList()

    override fun <T> createItem(config: CreateItemConfig): T {
        if (config !is CreateItemConfig.Camera) throw IllegalArgumentException("Unsupported config type")
        val item = Camera(config.name, engine, config.scene)
        addItem(item)
        return item as T
    }
}