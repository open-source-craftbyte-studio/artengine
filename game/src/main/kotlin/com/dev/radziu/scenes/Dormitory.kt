package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Bed
import main.kotlin.com.dev.radziu.objects.Desk
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.StaticObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard
import java.util.Timer
import java.util.TimerTask

const val DORMITORY_SCENE = "dormitory_scene"

@Suppress("unused")
class Dormitory : GameScene(DORMITORY_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/dormitoryBG.png"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)

        val bed = createObject("Bed", Bed::class)
        bed.setAtCenterOfPoint(center.first - 600, center.second - 200)
        createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)

        val desk = createObject("Desk", Desk::class)
        desk.setAtCenterOfPoint(center.first + 700, center.second - 300)

        val door = createObject("Door", Door::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)

        val bin = createObject("bin", StaticObject::class)
        bin.loadSprite("/static/bin.png", 50, 50)
        bin.setAtCenterOfPoint(center.first + 650, center.second - 300)

        val book = createObject("book", StaticObject::class)
        book.loadSprite("/static/book.png", 200, 200)
        book.setAtCenterOfPoint(center.first + 400, center.second - 300)

        val chair = createObject("chair", StaticObject::class)
        chair.loadSprite("/static/chair.png", 100, 100)
        chair.setAtCenterOfPoint(center.first - 650, center.second - 60)

        val pizza = createObject("pizza", StaticObject::class)
        pizza.loadSprite("/static/pizza.png", 160, 160)
        pizza.setAtCenterOfPoint(center.first, center.second)

        val shelff = createObject("shelff", StaticObject::class)
        shelff.loadSprite("/static/shelff.png", 100, 100)
        shelff.setAtCenterOfPoint(center.first - 750, center.second - 200)

        val wardrobe = createObject("wardrobe", StaticObject::class)
        wardrobe.loadSprite("/static/wardrobe.png", 200, 200)
        wardrobe.setAtCenterOfPoint(center.first - 700, center.second - 300)

        val wardrobe1 = createObject("wardrobe", StaticObject::class)
        wardrobe1.loadSprite("/static/wardrobe.png", 200, 200)
        wardrobe1.setAtCenterOfPoint(center.first -550, center.second - 300)

        val fridge = createObject("fridge", StaticObject::class)
        fridge.loadSprite("/static/fridge.png", 100, 100)
        fridge.setAtCenterOfPoint(center.first - 700, center.second - 140)
    }

    override fun earlyUpdate() {
        hud.updatePos()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }

        if (!isFirstTime) {
            Timer().schedule(object : TimerTask() {
                override fun run() {
                    eventManager.emit(OpenNote(i18n.T("note.dormitory_note")))
                    isFirstTime = true
                }
            }, 500)
        }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "${isFirstTime}.scenes.${name}.isFirstTime") == "true"
        if (isFirstTime) disable()
    }
}