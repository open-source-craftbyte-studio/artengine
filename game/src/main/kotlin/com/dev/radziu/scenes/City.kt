package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.managers.eventManager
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
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City : GameScene(CITY_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject(HUD_NAME, HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.png"
        val center = mainCamera.getCenterPoint()

        val grass = createObject("grass", StaticObject::class, -4000.0, center.second + 150)
        grass.loadSprite("/static/grass.png", 8000, 1500)
        grass.physics.enabled = false

        createObject("Shop", Shop::class, center.first - 2000.0, center.second - 50)
        createObject("School", School::class, center.first - 1000.0, center.second - 50)
        createObject("Bursa", Dormitory::class, center.first, center.second - 150)

        utils.generatePositionsBetween(13, 2400.0, -2500.0, 0.02f)
            .forEachIndexed { index, x ->
                val tree = createObject("tree${index + 1}", StaticObject::class)
                tree.loadSprite("/static/tree.png", 400, 400)
                tree.setAtCenterOfPoint(x, center.second + 50)
            }

        createObject("Hobo", Hobo::class, center.first - 2300.0, center.second + 250.0)
        player.setAtCenterOfPoint(center.first, center.second + 380)
        player.setMoveBox(
            center.second + 200,
            center.second + 700,
            center.first - 2300,
            center.first + 500,
        )

        val rock = createObject("rock", StaticObject::class)
        rock.loadSprite("/static/rock.png", 30, 30)
        rock.setAtCenterOfPoint(center.first - 200, center.second + 450)
        rock.physics.static = false
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
        player.enable()

        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.T("note.welcome")))
            isFirstTime = true
        }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
        player.disable()
    }

    override fun earlyUpdate() {
        mainCamera.x = player.x.toInt().minus((game.window.windowWidth / 2).toInt())
        mainCamera.y = player.y.toInt().minus((game.window.windowHeight / 1.4f).toInt())

        backgroundImage = "/scenes/backgrounds/bg-night.png"
        if (timeManager.hour > 6) {
            backgroundImage = "/scenes/backgrounds/bg-mid.png"
        }

        if (timeManager.hour > 10) {
            backgroundImage = "/scenes/backgrounds/bg.png"
        }

        if (timeManager.hour > 17) {
            backgroundImage = "/scenes/backgrounds/bg-mid.png"
        }

        if (timeManager.hour > 20) {
            backgroundImage = "/scenes/backgrounds/bg-night.png"
        }
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime") == "true"
        if (isFirstTime) disable()
    }
}