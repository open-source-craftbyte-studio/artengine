package com.artengine.types.scene.impl

import com.artengine.Engine
import com.artengine.shared.CreateItemConfig
import com.artengine.shared.Manager
import com.artengine.types.scene.ISceneManager
import org.reflections.Reflections
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
class SceneManager(
    val engine: Engine
): Manager<Scene>, ISceneManager {
    override val items: ConcurrentLinkedQueue<Scene> = ConcurrentLinkedQueue()
    override var sortedItems: List<Scene> = emptyList()

    override fun init(domain: String) {
        val reflections = Reflections(domain)
        val sceneClasses = reflections.getSubTypesOf(Scene::class.java)

        sceneClasses.forEach { sceneClass ->
            if (sceneClass.getCanonicalName() != "com.artengine.scenes.SplashScreenScene") {
                val scene = sceneClass.getDeclaredConstructor().newInstance()
                addItem(scene)
            }
        }

        items.forEach { scene ->
            scene.onInit()
            scene.setIsInitialized(true)
        }
    }

    override fun reloadScene(scene: Scene) {
        try {
            val clazz = Class.forName(scene.javaClass.name)
            val newScene = clazz.getDeclaredConstructor().newInstance() as Scene

            removeItem(scene)
            addItem(newScene)

            newScene.onInit()
            newScene.setIsInitialized(true)
        } catch (e: Exception) {
            error("Class not found: ${scene.javaClass.name}")
        }
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T> createItem(config: CreateItemConfig): T {
        if (config !is CreateItemConfig.Scene) throw IllegalArgumentException("${config::class.simpleName} must be a SceneConfig")
        val item = Scene(config.name, engine)
        addItem(item)
        return item as T
    }

    override fun earlyUpdate() {
        items.forEach { item -> if (item.isEnabled()) item.earlyUpdate() }
        items.forEach { item -> if (item.isEnabled()) item.earlyUpdateScene() }
    }

    override fun update() {
        items.forEach { item -> if (item.isEnabled()) item.update() }
        items.forEach { item -> if (item.isEnabled()) item.updateScene() }
    }

    override fun lateUpdate() {
        items.forEach { item -> if (item.isEnabled()) item.lateUpdate() }
        items.forEach { item -> if (item.isEnabled()) item.lateUpdateScene() }
    }
}