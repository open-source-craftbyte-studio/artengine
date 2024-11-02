package objects.objOne

import lib.types.GameScene
import lib.types.`object`.GameObject

class ObjOne(name: String, scene: GameScene) : GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            path("/sprites/death.png"),
            80,
            80,
            1,
        )
    }

    override fun onEnterCollision(other: GameObject) {
        if (other.name == "human") {
            assignedGameScene.soundManger
                .createSound("gun", path("/sounds/gun.wav"))
                .playOneShot(0.6f)

            destroy()
        }
    }
}