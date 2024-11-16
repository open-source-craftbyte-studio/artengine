package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.GameSound
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.ui.Calendar
import main.kotlin.com.dev.radziu.ui.Clock
import main.kotlin.com.dev.radziu.objects.ObjectOne
import main.kotlin.com.dev.radziu.objects.ObjectThree
import main.kotlin.com.dev.radziu.objects.ObjectTwo
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.EnergyDisplay
import main.kotlin.com.dev.radziu.ui.MoneyDisplay
import main.kotlin.com.dev.radziu.ui.MonsterDisplay

const val CITY_SCENE = "city_scene"

@Suppress("unused")
class City: GameScene(CITY_SCENE) {
    private var musicLoop: GameSound? = null
    private var player: GameObject? = null

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.jpg"
        musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")

        val center = mainCamera.getCenterPoint()

        player = createObject("player", Player::class)
        player?.setAtCenterOfPoint(center.first - 100, center.second + 200)

        val enemy = createObject("reaper", ObjectOne::class)
        enemy.setAtCenterOfPoint(center.first + 170, center.second + 280)

        val wall0 = createObject("wall0", ObjectTwo::class)
        wall0.setAtCenterOfPoint(center.first - 200, center.second + 340)

        val wall1 = createObject("wall1", ObjectTwo::class)
        wall1.setAtCenterOfPoint(center.first + 200, center.second + 340)

        val box = createObject("box", ObjectThree::class)
        box.setAtCenterOfPoint(center.first + 250, center.second + 300)

        createObject("clock", Clock::class)
        createObject("calendar", Calendar::class)
        createObject("energyDisplay", EnergyDisplay::class)
        createObject("moneyDisplay", MoneyDisplay::class)
        createObject("monsterDisplay", MonsterDisplay::class)
    }

    override fun onEnable() {
        musicLoop?.fadeIn(4000, 0.1f, 0.7f){ volume -> musicLoop?.loop(volume)}
        timeManager.startTimeLoop()
    }

    override fun onDisable() {
        musicLoop?.fadeOut(1000)
        timeManager.stopTimeLoop()
    }

    override fun update() {
        if (inputManager.onPress(KEY._ESCAPE)) {
            val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
            sceneMainMenu?.enable()
            sceneMainMenu?.mainCamera?.enable()

            disable()
        }

        if (inputManager.onPress(KEY._X)) {
            val sceneZabka = sceneManager.getSceneByName(ZABKA_SCENE)
            sceneZabka?.enable()
            sceneZabka?.mainCamera?.enable()

            disable()
        }

        if (player != null) {
            mainCamera.x = player?.x?.toInt()?.minus((game.window.windowWidth / 2)) ?: 0
            mainCamera.y = player?.y?.toInt()?.minus((game.window.windowHeight / 2)) ?: 0
        }
    }
}