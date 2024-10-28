package objects.objTwo

import lib.types.GameObject

class ObjTwo(name: String): GameObject(name) {
    override fun onInit() {
        setSprite(
            path("/sprites/wall.jpg"),
            300,
            30,
            0,
        )
    }
}