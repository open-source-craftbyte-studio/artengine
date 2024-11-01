package lib.managers

import lib.types.GameScene
import java.io.File
import java.util.UUID

val sceneManager: SceneManager = SceneManager()

class SceneManager {
    val gameScenes = ArrayList<GameScene>()

    fun init() {
        val folder = File("./src/scenes").absoluteFile
        val files = folder.listFiles { _, name -> name.endsWith(".kt") }

        files?.forEach { file ->
            val className = file.nameWithoutExtension

            try {
                val clazz = Class.forName("scenes.$className")
                val gameScene = clazz.getDeclaredConstructor().newInstance() as GameScene
                gameScenes.add(gameScene)
            } catch (e: Exception) {
                println("Class not found: $className")
            }
        }

        gameScenes.forEach { scene ->
            scene.onInit()
            scene.initialized = true
        }
    }

    fun getSceneByName(name: String): GameScene? {
        return gameScenes.find { it.name == name }
    }

    @Suppress("unused")
    fun getSceneByUUID(uuid: UUID): GameScene? {
        return gameScenes.find { it.getId() == uuid }
    }
}