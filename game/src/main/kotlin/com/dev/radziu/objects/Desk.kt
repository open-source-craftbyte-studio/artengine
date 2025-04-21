package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.ui.HUD.Learn

class Desk(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/desk.png",
            100,
            96,
            4,
        )

        x = 700.0
        y = 400.0
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        speakModule.displayDefault(i18n.T("unique.deskText"))
        if (!player!!.freezeLoop && getDistanceTo(player!!) <= 200) {
            val learnHUD = assignedGameScene.getGameObject("learnHUD") as Learn
            if (inputManager.onPress(KEY._F) && !learnHUD.isEnabled()) {
                learnHUD.enable()
                player!!.freezeLoop = true
            }
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}