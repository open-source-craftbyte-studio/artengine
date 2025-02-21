package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.Dormitory
import main.kotlin.com.dev.radziu.objects.Hobo
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.School
import main.kotlin.com.dev.radziu.objects.Shop
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City : GameScene(CITY_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.png"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(1700.0, center.second + 280)

        val shop = createObject("Shop", Shop::class)
        shop.setAtCenterOfPoint(0.0, center.second + 100)

        val hobo = createObject("Hobo", Hobo::class, -500.0, center.second + 200.0)

        val school = createObject("School", School::class)
        school.setAtCenterOfPoint(900.0, center.second + 100)

        val dormitory = createObject("Bursa", Dormitory::class)
        dormitory.setAtCenterOfPoint(1700.0, center.second + 50)
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
        player.enable()
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
        player.disable()
    }

    override fun earlyUpdate() {
        mainCamera.x = player.x.toInt().minus((game.window.windowWidth / 2).toInt())
        mainCamera.y = player.y.toInt().minus((game.window.windowHeight / 1.4f).toInt())
        hud.updatePos()
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scene.${name}.test", "test")
    }

    fun load(fileName: String) {}
}