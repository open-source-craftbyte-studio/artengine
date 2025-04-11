package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD
import java.util.Timer
import java.util.TimerTask

const val SCHOOL_SCENE = "school_scene"

@Suppress("unused")
class School : GameScene(SCHOOL_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)


        val door = createObject("Door", Door::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)

        val door1 = createObject("Door1", SchoolDoor::class)
        door1.directionScene = SCHOOL_LIBRARY
        door1.setAtCenterOfPoint(center.first - 600, center.second - 300)

        val door2 = createObject("Door2", SchoolDoor::class)
        door2.directionScene = SCHOOL_GRAPHIC_LAB
        door2.setAtCenterOfPoint(center.first - 500, center.second - 300)

        val door3 = createObject("Door3", SchoolDoor::class)
        door3.directionScene = SCHOOL_PROGRAMMING_LAB
        door3.setAtCenterOfPoint(center.first + 500, center.second - 300)

        val door4 = createObject("Door4", SchoolDoor::class)
        door4.directionScene = SCHOOL_DESIGN_LAB
        door4.setAtCenterOfPoint(center.first + 600, center.second - 300)

        createObject("Rector", Rector::class, center.first - 570, center.second + 100)

        val positions2 = listOf(-500.0, -600.0)
        positions2.forEachIndexed { index, x ->
            val gips = createObject("gips${index + 1}", StaticObject::class)
            gips.loadSprite("/static/gips.png", 150, 150)
            gips.setAtCenterOfPoint(center.first + x, center.second + 100)
        }

        val positions3 = listOf(-50.0, 50.0)
        positions3.forEachIndexed { index, x ->
            val coffe = createObject("coffe${index + 1}", StaticObject::class)
            coffe.loadSprite("/static/coffe.png", 150, 150)
            coffe.setAtCenterOfPoint(center.first + x, center.second - 300)
        }

        val positions5 = listOf(-140.0, 140.0)
        positions5.forEachIndexed { index, x ->
            val bench = createObject("bench${index + 1}", StaticObject::class)
            bench.loadSprite("/static/bench.png", 200, 100)
            bench.setAtCenterOfPoint(center.first + x, center.second - 286)
        }

        val positions4 = listOf(400.0, -400.0)
        positions4.forEachIndexed { index, x ->
            val fire = createObject("fire${index + 1}", StaticObject::class)
            fire.loadSprite("/static/fire.png", 70, 70)
            fire.setAtCenterOfPoint(center.first + x, center.second - 300)
        }
    }

    override fun earlyUpdate() {
        hud.updatePos()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }

        if (!isFirstTime) {
            Timer().schedule(object : TimerTask() {
                override fun run() {
                    eventManager.emit(OpenNote(i18n.T("note.school_note")))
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