package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City : GameScene(CITY_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.jpg"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first - 100, center.second + 200)

        createObject("HUD", HUD::class)
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
        player.enable()
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
        player.disable()
    }

    override fun update() {
        mainCamera.x = player.x.toInt().minus((game.window.windowWidth / 2))
        mainCamera.y = player.y.toInt().minus((game.window.windowHeight / 2))
    }
}