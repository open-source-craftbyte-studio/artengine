package lib.managers

import lib.types.GameScene
import java.util.UUID
import java.util.concurrent.ConcurrentLinkedQueue

val sceneManager: SceneManager = SceneManager()

@Suppress("unused")
class SceneManager {
    val gameScenes: ConcurrentLinkedQueue<GameScene> = ConcurrentLinkedQueue()

    fun init() {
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
        gameScenes.removeIf { it.id == uuid }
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