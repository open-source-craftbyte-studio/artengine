package main.kotlin.com.dev.radziu.services

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.config

val workManager = WorkManager()

class WorkManager {
    fun startWork(assignedGameScene: GameScene) {
        if (playerStats.work) {
            (assignedGameScene.getGameObject(PLAYER_OBJECT) as Player).spawnSpeechBubble(i18n.t("unique.work_again"))
            return
        }
        try {
            playerStats.useEnergy(config.workEnergy)
            soundMixer.playWorkSound()
            (assignedGameScene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.t("unique.working")) {
                playerEquipment.addCash(playerStats.skillTree.workCash)
                timeManager.skipTime(playerStats.skillTree.workTimeHours, playerStats.skillTree.workTimeMinutes)
                playerStats.addExp(playerStats.skillTree.workExp)
                playerStats.work = true
            }
        } catch (_: Exception) {
            (assignedGameScene.getGameObject(PLAYER_OBJECT) as Player).spawnSpeechBubble(i18n.t("unique.tired"))
        }
    }
}