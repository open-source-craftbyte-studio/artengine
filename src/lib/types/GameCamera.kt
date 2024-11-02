package lib.types

import java.util.*

@Suppress("unused")
open class GameCamera(val gameScene: GameScene) {
    val id: UUID = UUID.randomUUID()
    var enabled: Boolean = false

    var x: Int = 0
    var y: Int = 0

    fun enable() {
        enabled = true
    }

    fun disable() {
        enabled = false
    }
}