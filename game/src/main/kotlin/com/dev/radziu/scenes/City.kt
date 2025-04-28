package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.peoples.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.buildings.Dormitory
import main.kotlin.com.dev.radziu.objects.peoples.Hobo
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.buildings.School
import main.kotlin.com.dev.radziu.objects.buildings.Shop
import main.kotlin.com.dev.radziu.custom.StaticObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City : GameScene(CITY_SCENE) {
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hobo = createObject("Hobo", Hobo::class)
    private var hud = createObject(HUD_NAME, HUD::class)
    private var isFirstTime = false
    private var workPosition = listOf(0.0, 0.0)
    private var pausePosition = listOf(0.0, 0.0)

    private val night = loadBackground("/scenes/backgrounds/bg-night.png")
    private val late = loadBackground("/scenes/backgrounds/bg-mid.png")
    private val day = loadBackground("/scenes/backgrounds/bg.png")

    override fun onInit() {
        backgroundImage = day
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

        workPosition = listOf(center.first - 2300.0, center.second + 250.0)
        pausePosition = listOf(center.first - 3300.0, center.second + 250.0)

        player.setAtCenterOfPoint(center.first, center.second + 380)
        player.setMoveBox(
            center.second + 200,
            center.second + 700,
            center.first - 2300,
            center.first + 500,
        )

        val size = utils.scaleToHeight(0.15f, 394, 285)
        val rock = createObject("rock", StaticObject::class)
        rock.loadSprite("/static/rock.png", size.first, size.second)
        rock.setAtCenterOfPoint(center.first - 200, center.second + 390)
        rock.physics.static = false
    }

    override fun onEnable() {
        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.t("note.welcome")))
            isFirstTime = true
        }

        val targetCenter = if (timeManager.hour in 17..23 || timeManager.hour in 0..4) workPosition else pausePosition
        hobo.setAtCenterOfPoint(targetCenter[0], targetCenter[1])
        hud.enable()
    }

    override fun onDisable() {
        hud.disable()
    }

    override fun earlyUpdate() {
        mainCamera.x = player.x.toInt().minus((game.window.windowWidth / 2))
        mainCamera.y = player.y.toInt().minus((game.window.windowHeight / 1.4f).toInt())

        backgroundImage = when (timeManager.hour) {
            in 21..23, in 0..6 -> night
            in 18..20 -> late
            in 11..17 -> day
            in 7..10 -> late
            else -> night
        }

        val targetCenter = if (timeManager.hour in 17..23 || timeManager.hour in 0..4) workPosition else pausePosition
        utils.moveWithSpeedToCenter(
            hobo,
            targetCenter[0],
            targetCenter[1],
            200.0,
        )

        if (targetCenter == workPosition) hobo.startShift()
        else hobo.stopShift()
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "scenes.${name}.isFirstTime") == "true"
    }
}