package main.kotlin.com.dev.radziu.objects.kids

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.PC
import main.kotlin.com.dev.radziu.objects.PC_STRING
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.ANASTAZJA_DIALOG_1
import main.kotlin.com.dev.radziu.services.ANASTAZJA_DIALOG_2
import main.kotlin.com.dev.radziu.services.ANASTAZJA_DIALOG_3
import main.kotlin.com.dev.radziu.services.ANASTAZJA_DIALOG_4
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.dialogManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME

class Anastazja(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/Anastazja/sprites/sprite.png",
            60,
            108,
            4,
        )
    }

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)

        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (controlManager.isBusy(assignedGameScene)) return
        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
            listOf(
                ANASTAZJA_DIALOG_1 to { true },
                ANASTAZJA_DIALOG_2 to {
                    dialogManager.usedDialogs.contains(ANASTAZJA_DIALOG_1)
                            && playerEquipment.isCardPicked
                },
                ANASTAZJA_DIALOG_3 to {
                    dialogManager.areAllDone(arrayOf(ANASTAZJA_DIALOG_1, ANASTAZJA_DIALOG_2))
                            && (assignedGameScene.getGameObject(PC_STRING) as PC).condition1
                },
                ANASTAZJA_DIALOG_4 to {
                    dialogManager.areAllDone(arrayOf(ANASTAZJA_DIALOG_1, ANASTAZJA_DIALOG_2, ANASTAZJA_DIALOG_3))
                            && (assignedGameScene.getGameObject(PC_STRING) as PC).condition2
                }
            ).firstOrNull { (id, condition) ->
                !dialogManager.usedDialogs.contains(id) && condition()
            }?.let { (id, _) ->
                (assignedGameScene.getGameObject(HUD_NAME) as HUD).closeAll()
                dialogManager.startDialog(id, arrayOf(this, player))
            }
        }

        speakModule.displayDefault(i18n.T("unique.anastazjaText"))
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}