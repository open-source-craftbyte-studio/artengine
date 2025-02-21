package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val SCHOOL_GRAPHIC_LAB = "school_graphic_scene"

@Suppress("unused")
class SchoolGraphicLabLab : GameScene(SCHOOL_GRAPHIC_LAB) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private val door = createObject("door", SchoolDoor::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()
        createObject("anastazja", Anastazja::class, center.first + 50, center.second - 50)
        createObject("GraphicPC", GraphicPC::class, center.first - 600, center.second - 200)
        createObject("belferGraphic", BelferGraphic::class, center.first + 400, center.second - 50)

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE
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

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scene.${name}.test", "test")
    }

    fun load(fileName: String) {}
}