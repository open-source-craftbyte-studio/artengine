package com.gameEngineLib

import java.util.UUID;

open class Scene(name: String, enabled: Boolean = false, focusCamera: Boolean = false) {
    var gameObjects: MutableList<GameObject> = mutableListOf()
    var id: UUID = UUID.randomUUID()
    var name: String = ""
    var enabled: Boolean = false
        private set

    init {
        this.name = name
        this.enabled = enabled

        if (focusCamera) {
            renderCamera()
        }
    }

    open fun onInit() {}

    fun addObject(gameObject: GameObject) {
        gameObject.assignScene(this)
        gameObjects.add(gameObject)
    }

    fun removeObject(gameObject: GameObject) {
        gameObjects.remove(gameObject)
    }

    fun enable() {
        enabled = true
    }

    fun disable() {
        enabled = false
    }

    fun earlyUpdateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.enabled) {
                    gameObject.earlyUpdate()
                }
            }
        }
    }

    fun updateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.enabled) {
                    gameObject.update()
                }
            }
        }
    }

    fun lateUpdateScene() {
        if (enabled) {
            gameObjects.forEach { gameObject ->
                if (gameObject.enabled) {
                    gameObject.lateUpdate()
                }
            }
        }
    }

    fun renderCamera() {
        gameCanvas.cameraOnScene = this
    }
}

