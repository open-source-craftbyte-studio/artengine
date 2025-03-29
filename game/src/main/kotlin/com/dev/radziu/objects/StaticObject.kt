package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject

class StaticObject(name: String, scene: GameScene) : GameObject(name, scene) {
    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0
    }

    fun loadSprite(path: String, xSize: Int, ySize: Int, zIndex: Int = 0) {
        sprite.set(
            path,
            xSize,
            ySize,
            zIndex,
        )
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}