package com.gameEngineLib

import java.awt.*
import java.util.*

open class GameObject(name: String, var x: Int, var y: Int, var width: Int, var height: Int, var color: Color = Color.RED) {
    var id: UUID = UUID.randomUUID()
        private set
    var enabled: Boolean = false
        private set

    var name: String = ""

    var assignedScene: Scene? = null
        private set

    init {
        this.name = name
        onInit()
    }

    open fun onInit() {}
    open fun onEnable() {}
    open fun onDisable() {}

    open fun earlyUpdate() {}
    open fun update() {}
    open fun lateUpdate() {}
    open fun onDestroy() {}

    fun enable() {
        enabled = true
        onEnable()
    }

    fun disable() {
        enabled = false
        onDisable()
    }

    fun destroy() {
        onDestroy()
        assignedScene?.removeObject(this)
    }

    fun assignScene (scene: Scene) {
        assignedScene = scene
    }

    fun draw(g: Graphics) {
        g.color = color
        g.fillRect(x, y, width, height)
    }
}