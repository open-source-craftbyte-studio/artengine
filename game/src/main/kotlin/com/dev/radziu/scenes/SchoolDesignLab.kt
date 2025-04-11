package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val SCHOOL_DESIGN_LAB = "school_design_scene"

@Suppress("unused")
class SchoolDesignLab : GameScene(SCHOOL_DESIGN_LAB) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private val door = createObject("door", SchoolDoor::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE

        val positions = listOf(350.0, -150.0, -750.0)
        positions.forEachIndexed { index, x ->
            if (index == 2) {
                createObject("DesignPC", DesignPC::class, center.first + x - 40, center.second - 230)
            } else {
                val desk = createObject("desk${index + 1}", StaticObject::class)
                desk.loadSprite("/static/sdesk.png", 100, 100)
                desk.setAtCenterOfPoint(center.first + x, center.second - 200)
            }

            val desk2 = createObject("desk${index + 4}", StaticObject::class)
            desk2.loadSprite("/static/sdesk.png", 100, 100)
            desk2.setAtCenterOfPoint(center.first + x, center.second)

            val desk3 = createObject("desk${index + 7}", StaticObject::class)
            desk3.loadSprite("/static/sdesk.png", 100, 100)
            desk3.setAtCenterOfPoint(center.first + x, center.second + 200)
        }

        val desk = createObject("bdesk", StaticObject::class)
        desk.loadSprite("/static/bdesk.png", 120, 100)
        desk.setAtCenterOfPoint(center.first + 650, center.second - 200)

        val board = createObject("board", StaticObject::class)
        board.loadSprite("/static/board.png", 200, 200)
        board.setAtCenterOfPoint(center.first + 500, center.second - 300)

        val skeleton = createObject("skeleton", StaticObject::class)
        skeleton.loadSprite("/static/sceleton.png", 150, 150)
        skeleton.setAtCenterOfPoint(center.first - 500, center.second - 300)

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        createObject("belferDesgin", BelferDesign::class, center.first + 700, center.second - 230)
        createObject("alex", Alex::class, center.first -140.0, center.second - 60.0)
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