package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.scenes.BURSA_SCENE
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.scenes.ZABKA_SCENE
import main.kotlin.com.dev.radziu.services.timeManager

class HUD(name: String, scene: GameScene) : GameObject(name, scene) {
    var player: Player? = null

    init {
        assignedGameScene.createObject("clock", Clock::class)
        assignedGameScene.createObject("calendar", Calendar::class)
        assignedGameScene.createObject("energyDisplay", EnergyDisplay::class)
        assignedGameScene.createObject("moneyDisplay", MoneyDisplay::class)
        assignedGameScene.createObject("monsterDisplay", MonsterDisplay::class)
    }

    override fun onEnable() {
        timeManager.startTimeLoop()
    }

    override fun onDisable() {
        timeManager.stopTimeLoop()
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (player!!.freezeLoop) return

        if (inputManager.onPress(KEY._ESCAPE) && assignedGameScene.name != MAIN_MENU_SCENE) {
            val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
            sceneMainMenu?.enable()
            sceneMainMenu?.mainCamera?.enable()

            assignedGameScene.disable()
        }

        if (inputManager.onPress(KEY._1) && assignedGameScene.name != CITY_SCENE) {
            val sceneCity = sceneManager.getSceneByName(CITY_SCENE)
            sceneCity?.enable()
            sceneCity?.mainCamera?.enable()

            assignedGameScene.disable()
        }
        if (inputManager.onPress(KEY._2) && assignedGameScene.name != ZABKA_SCENE) {
            val sceneZabka = sceneManager.getSceneByName(ZABKA_SCENE)
            sceneZabka?.enable()
            sceneZabka?.mainCamera?.enable()

            assignedGameScene.disable()
        }
        if (inputManager.onPress(KEY._3) && assignedGameScene.name != BURSA_SCENE) {
            val sceneBursa = sceneManager.getSceneByName(BURSA_SCENE)
            sceneBursa?.enable()
            sceneBursa?.mainCamera?.enable()

            assignedGameScene.disable()
        }
    }
}

