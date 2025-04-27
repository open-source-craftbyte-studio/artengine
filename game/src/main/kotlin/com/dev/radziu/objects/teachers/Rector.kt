package main.kotlin.com.dev.radziu.objects.teachers

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.RECTOR_DIALOG_1
import main.kotlin.com.dev.radziu.services.RECTOR_DIALOG_2
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.dialogManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.mission17
import main.kotlin.com.dev.radziu.services.mission18
import main.kotlin.com.dev.radziu.services.mission19
import main.kotlin.com.dev.radziu.services.missionManager

class Rector(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/rector.png",
            45,
            109,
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
        if (!dialogManager.usedDialogs.contains(RECTOR_DIALOG_1)) {
            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                dialogManager.startDialog(RECTOR_DIALOG_1, arrayOf(this, player as Player))
            }
            return
        }

        val missionA = missionManager.getMission(mission17.id)
        val missionB = missionManager.getMission(mission18.id)
        val missionC = missionManager.getMission(mission19.id)

        if (
            !dialogManager.usedDialogs.contains(RECTOR_DIALOG_2)
            && missionA != null && missionA.done
            && missionB != null && missionB.done
            && missionC != null && missionC.done
        ) {
            if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
                speakModule.speak(i18n.t("unique.rectorText"))
            }
            if (getDistanceTo(player!!) > 200 && speakModule.isSpeechBubbleActive )    speakModule.stopSpeak()

            if (getDistanceTo(player!!) <= 200 && inputManager.onPress(input.action)) {
                speakModule.stopSpeak()
                dialogManager.startDialog(RECTOR_DIALOG_2, arrayOf(this, player as Player))
            }
            return
        }
    }
}