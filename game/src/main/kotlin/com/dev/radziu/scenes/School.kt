package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val SCHOOL_SCENE = "school_scene"

@Suppress("unused")
class School : GameScene(SCHOOL_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)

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
        door2.setAtCenterOfPoint(center.first - 200, center.second - 300)

        val door3 = createObject("Door3", SchoolDoor::class)
        door3.directionScene = SCHOOL_PROGRAMMING_LAB
        door3.setAtCenterOfPoint(center.first + 200, center.second - 300)

        val door4 = createObject("Door4", SchoolDoor::class)
        door4.directionScene = SCHOOL_DESIGN_LAB
        door4.setAtCenterOfPoint(center.first + 600, center.second - 300)

        createObject("Rector", Rector::class, center.first - 200, center.second)

        val positions2 = listOf(400.0, -400.0)
        positions2.forEachIndexed { index, x ->
            val gips = createObject("gips${index + 1}", StaticObject::class)
            gips.loadSprite("/static/gips.png", 150, 150)
            gips.setAtCenterOfPoint(center.first + x, center.second)
        }
    }

    override fun earlyUpdate() {
        hud.updatePos()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}