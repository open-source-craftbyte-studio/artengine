package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject

class ObjectOne(name: String, scene: GameScene) : GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            "/objects/objectOne/sprites/death.png",
            80,
            80,
            1,
        )
    }

    override fun onEnterCollision(other: GameObject) {
        if (other.name == "human") {
            assignedGameScene.soundManger
                .createSound("gun", "/objects/objectOne/sounds/gun.wav")
                .playOneShot(0.6f)

            destroy()
        }
    }
}