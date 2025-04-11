package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Dormitory
import main.kotlin.com.dev.radziu.objects.Hobo
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.School
import main.kotlin.com.dev.radziu.objects.Shop
import main.kotlin.com.dev.radziu.objects.StaticObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD
import java.util.Timer
import java.util.TimerTask

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City : GameScene(CITY_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.png"

        val center = mainCamera.getCenterPoint()

        val grass = createObject("grass", StaticObject::class, -4000.0, center.second + 150)
        grass.loadSprite("/static/grass.png", 8000, 1500)
        grass.physics.enabled = false

        createObject("Shop", Shop::class, center.first - 2000.0, center.second - 50)
        createObject("School", School::class, center.first -1000.0, center.second - 50)
        createObject("Bursa", Dormitory::class, center.first, center.second - 150)

        val positions = listOf(1900.0, 1500.0, 1200.0, 900.0, 500.0, 200.0, -200.0, -500.0, -700.0, -1000.0, -1400.0)
        positions.forEachIndexed { index, x ->
            val tree = createObject("tree${index + 1}", StaticObject::class)
            tree.loadSprite("/static/tree.png", 400, 400)
            tree.setAtCenterOfPoint(x, center.second + 50)
        }

        createObject("Hobo", Hobo::class, center.first - 2300.0, center.second + 250.0)
        player.setAtCenterOfPoint(center.first, center.second + 380)

        val rock = createObject("rock", StaticObject::class)
        rock.loadSprite("/static/rock.png", 30, 30)
        rock.setAtCenterOfPoint(center.first - 200, center.second + 450)
        rock.physics.enabled = true
        rock.physics.static = false
        rock.physics.gravity = 0.0
        rock.physics.mass = 1.0
        rock.physics.friction = 0.99
        rock.physics.bounciness = 0.1
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
        player.enable()

        if (!isFirstTime) {
            Timer().schedule(object : TimerTask() {
                override fun run() {
                    eventManager.emit(OpenNote(i18n.T("note.welcome")))
                    isFirstTime = true
                }
            }, 500)
        }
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
        saveManager.saveData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime") == "true"
        if (isFirstTime) disable()
    }
}