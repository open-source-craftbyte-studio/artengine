package main.kotlin.com.dev.radziu.services

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.utils.config

val shopManger = ShopManger()

class ShopManger {
    fun buyMonster(scene: GameScene) {
        try {
            playerEquipment.spendCash(config.monsterPrice)
            playerEquipment.addMonster(1)
        } catch (_: Exception) {
            (scene.getGameObject(PLAYER_OBJECT) as Player).spawnSpeechBubble(i18n.T("unique.brokiee"))
        }
    }
}