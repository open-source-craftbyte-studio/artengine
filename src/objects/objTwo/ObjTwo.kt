package objects.objTwo

import lib.types.`object`.GameObject

class ObjTwo(name: String): GameObject(name) {
    override fun onInit() {
        sprite.set(
            path("/sprites/wall.jpg"),
            300,
            30,
            0,
        )
    }
}