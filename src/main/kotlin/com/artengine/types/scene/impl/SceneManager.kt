package com.artengine.types.scene.impl

import com.artengine.Engine
import com.artengine.types.scene.ISceneManager
import org.reflections.Reflections
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.UUID

@Suppress("unused")
class SceneManager(
    val engine: Engine
): ISceneManager {
    private val scenes: ConcurrentLinkedQueue<Scene> = ConcurrentLinkedQueue()

    override fun init(domain: String) {
        val reflections = Reflections(domain)
        val sceneClasses = reflections.getSubTypesOf(Scene::class.java)

        sceneClasses.forEach { sceneClass ->
            if (
                sceneClass.getCanonicalName() != "com.artengine.boot.IntroScene" &&
                sceneClass.getCanonicalName() != "com.artengine.boot.Intro"
            ) {
                val scene = sceneClass.getDeclaredConstructor().newInstance()
                scenes.add(scene)
            }
        }

        scenes.forEach { scene ->
            scene.onInit()
            scene.setIsInitialized(true)
        }
    }

    override fun getSceneByName(name: String): Scene? {
        return scenes.find { it.getName() == name }
    }

    override fun getSceneById(id: UUID): Scene? {
        return scenes.find { it.getId() == id }
    }

    override fun addScene(scene: Scene) {
        scenes.add(scene)
    }

    override fun removeSceneById(id: UUID) {
        val scene = scenes.find { it.getId() == id }
        if (scene != null) {
            scene.disable()
            scenes.removeIf { it.getId() == id }
        }
    }

    override fun reloadScene(id: UUID) {
        val scene = getSceneById(id) ?: error("Scene not found: $id")

        try {
            val clazz = Class.forName(scene.javaClass.name)
            val newScene = clazz.getDeclaredConstructor().newInstance() as Scene

            removeSceneById(scene.getId())
            scenes.add(newScene)
            newScene.onInit()
            newScene.setIsInitialized(true)
        } catch (e: Exception) {
            error("Class not found: ${scene.javaClass.name}")
        }
    }

    override fun earlyUpdate() {
        scenes.forEach { scene -> if (scene.isEnabled()) scene.earlyUpdate() }
        scenes.forEach { scene -> if (scene.isEnabled()) scene.earlyUpdateScene() }
    }

    override fun update() {
        scenes.forEach { scene -> if (scene.isEnabled()) scene.update() }
        scenes.forEach { scene -> if (scene.isEnabled()) scene.updateScene() }
    }

    override fun lateUpdate() {
        scenes.forEach { scene -> if (scene.isEnabled()) scene.lateUpdate() }
        scenes.forEach { scene -> if (scene.isEnabled()) scene.lateUpdateScene() }
    }
}