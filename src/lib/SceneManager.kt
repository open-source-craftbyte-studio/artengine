package com.gameEngineLib

import java.io.File
import java.util.UUID;

var sceneManager: SceneManager? = null

class SceneManager {
    var scenes = ArrayList<Scene>()

    init {
        val folder = File("./src/scenes").absoluteFile
        val files = folder.listFiles { _, name -> name.endsWith(".kt") }

        files?.forEach { file ->
            val className = file.nameWithoutExtension

            try {
                val clazz = Class.forName("scenes." + className)
                var x = clazz.getDeclaredConstructor().newInstance() as Scene
                scenes.add(x)
            } catch (e: Exception) {
                println("Class not found: $className")
            }
        }
    }

    fun createAndAddScene(name: String): Scene {
        var scene = createScene(name)
        addScene(scene)
        return scene
    }

    fun createScene(name: String) : Scene {
        var scene = Scene(name)
        scene.enable()
        return scene
    }

    fun addScene(scene : Scene) {
        scenes.add(scene)
    }

    fun getSceneByName(name: String) : Scene? {
        return scenes.find { it.name == name }
    }

    fun getSceneByUUID(uuid: UUID) : Scene? {
        return scenes.find { it.id == uuid }
    }
}