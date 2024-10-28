package objects.objTwo

import lib.types.GameObject

class ObjTwo(name: String): GameObject(name) {
    override fun onInit() {
        setSprite(
            path("/sprites/wall.jpg"),
            100,
            100,
            0,
        )
    }
}