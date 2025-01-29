package main.kotlin.com.dev.radziu.scenes

import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.Alex
import main.kotlin.com.dev.radziu.objects.Anastazja
import main.kotlin.com.dev.radziu.objects.Card
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.Dorian
import main.kotlin.com.dev.radziu.objects.GraphicPC
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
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
        player.setAtCenterOfPoint(center.first + 700, center.second + 300)

        createObject("alex", Alex::class, 100.0, 500.0)
        createObject("dorian", Dorian::class, 400.0, 500.0)
        createObject("anastazja", Anastazja::class, 700.0, 500.0)
        createObject("GraphicPC", GraphicPC::class, 1300.0, 700.0)
        createObject("card", Card::class, 1000.0, 500.0)

        val door = createObject("Door", Door::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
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