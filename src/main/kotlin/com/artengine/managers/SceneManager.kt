package com.artengine.managers

import com.artengine.types.GameScene
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue

/**
 * Singleton instance of collection of all scenes.
 */
val sceneManager: SceneManager = SceneManager()

@Suppress("unused")
class SceneManager {
    val gameScenes: ConcurrentLinkedQueue<GameScene> = ConcurrentLinkedQueue()

    fun init(domain: String) {
        val reflections = org.reflections.Reflections(domain)
        val sceneClasses = reflections.getSubTypesOf(GameScene::class.java)

        sceneClasses.forEach { sceneClass ->
            val scene = sceneClass.getDeclaredConstructor().newInstance()
            sceneManager.gameScenes.add(scene)
        }

        gameScenes.forEach { scene ->
            scene.onInit()
            scene.flagInitializationDone()
        }
    }

    fun getSceneByName(name: String): GameScene? {
        return gameScenes.find { it.name == name }
    }

    fun getSceneByUUID(uuid: UUID): GameScene? {
        return gameScenes.find { it.id == uuid }
    }

    fun removeSceneByUUID(uuid: UUID) {
        val scene = gameScenes.find { it.id == uuid }
        if (scene != null) {
            scene.disable()

            scene.gameObjects.forEach { gameObject ->
                gameObject.disable()
                gameObject.destroy()
            }
            gameScenes.removeIf { it.id == uuid }
        }
    }

    fun reloadScene(uuid: UUID) {
        val scene = getSceneByUUID(uuid) ?: error("Scene not found: $uuid")

        try {
            val clazz = Class.forName(scene.javaClass.name)
            val newScene = clazz.getDeclaredConstructor().newInstance() as GameScene

            removeSceneByUUID(scene.id)
            gameScenes.add(newScene)
            newScene.onInit()
            newScene.flagInitializationDone()
        } catch (e: Exception) {
            error("Class not found: ${scene.javaClass.name}")
        }
    }
}