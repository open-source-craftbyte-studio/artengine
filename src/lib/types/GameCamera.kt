package lib.types

import java.util.*

open class GameCamera(gameScene: GameScene) {
    @Suppress("unused")
    var id: UUID = UUID.randomUUID()
        private set

    private var gameScene: GameScene? = null
    private var enabled: Boolean = false

    var x: Int = 0
    var y: Int = 0

    init {
        this.gameScene = gameScene
    }

    @Suppress("unused")
    fun getGameScene(): GameScene? {
        return gameScene
    }

    @Suppress("unused")
    fun setGameScene(gameScene: GameScene) {
        this.gameScene = gameScene
    }

    @Suppress("unused")
    fun getEnabled(): Boolean {
        return this.enabled
    }

    @Suppress("unused")
    fun enable() {
        enabled = true
    }

    @Suppress("unused")
    fun disable() {
        enabled = false
    }
}