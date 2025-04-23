package main.kotlin.com.dev.radziu.objects.peoples

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.*

class Employee(name: String, scene: GameScene) : GameObject(name, scene) {
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/Employee/sprites/sprite.png",
            60,
            100,
            4,
        )
    }

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)

        if (controlManager.isBusy(assignedGameScene)) return

        val player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
        if (!dialogManager.usedDialogs.contains(MONSTER_MISSION)) {
            if (getDistanceTo(player) <= 200 && !speakModule.isSpeechBubbleActive) {
                dialogManager.startDialog(MONSTER_MISSION, arrayOf(this, player))
            }
            return
        }

        if (getDistanceTo(player) <= 200) {
            if (inputManager.onPress(input.startWork)) workManager.startWork(assignedGameScene)
            if (inputManager.onPress(input.action)) shopManger.buyMonster(assignedGameScene)
        }

        speakModule.displayDefault(i18n.T("unique.frogText"))
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}