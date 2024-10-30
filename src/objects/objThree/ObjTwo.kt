package objects.objThree

import lib.types.`object`.GameObject

class ObjThree(name: String): GameObject(name) {
    override fun onInit() {
        sprite.set(
            path("/sprites/box.png"),
            50,
            50,
            0,
        )
    }
}