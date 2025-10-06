package com.artengine.shared

import com.artengine.types.scene.impl.Scene
import java.util.UUID

interface Object {
    fun getID(): UUID
    fun getName(): String
    fun getIndexPriority(): Int = 0
    fun getScene(): Scene?

    fun enable(): Unit
    fun disable(): Unit
    fun isEnabled(): Boolean
}