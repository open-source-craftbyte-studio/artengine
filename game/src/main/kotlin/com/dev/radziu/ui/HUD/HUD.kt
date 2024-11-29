package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.timeManager

class HUD(name: String, scene: GameScene) : GameObject(name, scene) {
    var player: Player? = null
    var clock = assignedGameScene.createObject("clockHUD", Clock::class)
    var resource = assignedGameScene.createObject("resourceHUD", Resource::class)
    var lvl = assignedGameScene.createObject("lvlHUD", Lvl::class)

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
    }

    fun updatePos() {
        this@HUD.clock.updatePos()
        resource.updatePos()
        this@HUD.lvl.updatePos()
    }
}

