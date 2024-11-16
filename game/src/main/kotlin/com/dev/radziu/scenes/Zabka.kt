package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.GameSound
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.ZabkaEmployee
import main.kotlin.com.dev.radziu.ui.Calendar
import main.kotlin.com.dev.radziu.ui.Clock
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.EnergyDisplay
import main.kotlin.com.dev.radziu.ui.MoneyDisplay
import main.kotlin.com.dev.radziu.ui.MonsterDisplay
import main.kotlin.com.dev.radziu.ui.TransitionBoard

const val ZABKA_SCENE = "zabka_scene"

@Suppress("unused")
class Zabka: GameScene(ZABKA_SCENE) {
    private var musicLoop: GameSound? = null
    private var player: GameObject? = null

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/shop.png"
        musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")

        val center = mainCamera.getCenterPoint()
        player = createObject("player", Player::class)
        player?.setAtCenterOfPoint(center.first - 100, center.second + 200)

        createObject("employee", ZabkaEmployee::class, 200.0, 500.0)
        createObject("clock", Clock::class)
        createObject("calendar", Calendar::class)
        createObject("energyDisplay", EnergyDisplay::class)
        createObject("moneyDisplay", MoneyDisplay::class)
        createObject("monsterDisplay", MonsterDisplay::class)
        createObject("transitionBoard", TransitionBoard::class, 0.0, 0.0, false)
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
            val sceneCity = sceneManager.getSceneByName(CITY_SCENE)
            sceneCity?.enable()
            sceneCity?.mainCamera?.enable()

            disable()
        }
    }
}