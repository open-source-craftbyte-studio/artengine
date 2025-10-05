package com.artengine.types.sound.impl

import com.artengine.shared.ItemConfig
import com.artengine.shared.Manager
import com.artengine.types.sound.ISoundManager
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
class SoundManager: Manager<Sound>, ISoundManager {
    override val items = ConcurrentLinkedQueue<Sound>()
    override var sortedItems: List<Sound> = emptyList()

    override fun <T> createItem(config: ItemConfig): T {
        if (config !is ItemConfig.SoundConfig) throw IllegalArgumentException("Unsupported config type")

        val item = Sound(config.name, config.filePath, this)
        addItem(item)
        return item as T
    }

    override fun stopAll() {
        items.forEach { it.stop() }
        items.clear()
    }
}