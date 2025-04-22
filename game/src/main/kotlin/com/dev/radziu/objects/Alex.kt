package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.*
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME

class Alex(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/Alex/sprites/sprite.png",
            60,
            109,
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
        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
            listOf(
                ALEX_DIALOG_1 to { true },
                ALEX_DIALOG_2 to {
                    dialogManager.usedDialogs.contains(ALEX_DIALOG_1)
                            && playerEquipment.isDesignBoardPicked
                },
                ALEX_DIALOG_3 to {
                    dialogManager.areAllDone(arrayOf(ALEX_DIALOG_1, ALEX_DIALOG_2))
                            && (assignedGameScene.getGameObject("PC") as DesignPC).dialogCreated
                },
                ALEX_DIALOG_4 to {
                    dialogManager.areAllDone(arrayOf(ALEX_DIALOG_1, ALEX_DIALOG_2, ALEX_DIALOG_3))
                            && (assignedGameScene.getGameObject("PC") as DesignPC).gdoCreated
                }
            ).firstOrNull { (id, condition) ->
                !dialogManager.usedDialogs.contains(id) && condition()
            }?.let { (id, _) ->
                (assignedGameScene.getGameObject(HUD_NAME) as HUD).closeAll()
                dialogManager.startDialog(id, arrayOf(this, player))
            }
        }

        speakModule.displayDefault(i18n.T("unique.alexText"))
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}