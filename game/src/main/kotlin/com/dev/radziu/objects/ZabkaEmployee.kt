package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.*
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME

class ZabkaEmployee(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/ZabkaEmployee/sprites/sprite.png",
            60,
            100,
            4,
        )
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (controlManager.isBusy(assignedGameScene)) return

        if (!dialogManager.usedDialogs.contains(MONSTER_MISSION)) {
            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                dialogManager.startDialog(MONSTER_MISSION, arrayOf(this, player as Player))
            }
            return
        }

        speakModule.displayDefault(i18n.T("unique.frogText"))

        handleWork()
        handleShopping()
    }

    fun handleWork() {
        if (!inputManager.onPress(input.startWork) || getDistanceTo(player!!) > 200) return

        try {
            playerStats.useEnergy(35f)
            (assignedGameScene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.T("unique.working")) {
                playerEquipment.addCash(playerStats.skillTree.workCash)
                timeManager.skipTime(playerStats.skillTree.workTimeHours, playerStats.skillTree.workTimeMinutes)
                playerStats.addExp(playerStats.skillTree.workExp)
            }
        } catch (_: Exception) {
            player?.spawnSpeechBubble(i18n.T("unique.tired"))
        }
    }

    fun handleShopping() {
        if (!inputManager.onPress(input.action) || getDistanceTo(player!!) > 200) return

        try {
            playerEquipment.spendCash(30f)
            playerEquipment.addMonster(1)
        } catch (_: Exception) {
            player?.spawnSpeechBubble(i18n.T("unique.brokiee"))
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}