package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.ui.hud.Learn
import main.kotlin.com.dev.radziu.utils.utils

class Desk(name: String, scene: GameScene) : GameObject(name, scene) {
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

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
        speakModule.displayDefault(i18n.T("unique.deskText"))

        if (utils.isInDistance(this, PLAYER_OBJECT, 200.0)) {
            val learnHUD = assignedGameScene.getGameObject("learnHUD") as Learn
            if (inputManager.onPress(input.action) && !learnHUD.isEnabled()) {
                learnHUD.enable()
            }
        }
    }
}