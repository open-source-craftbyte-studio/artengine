package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val SCHOOL_PROGRAMMING_LAB = "school_programming_scene"

@Suppress("unused")
class SchoolProgrammingLab : GameScene(SCHOOL_PROGRAMMING_LAB) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private val player = createObject(PLAYER_OBJECT, Player::class)
    private val hud = createObject("HUD", HUD::class)
    private val card = createObject("card", Card::class)
    private val door = createObject("door", SchoolDoor::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()
        createObject("dorian", Dorian::class, center.first + 50, center.second - 50)
        createObject("ProgrammingPC", ProgrammingPC::class, center.first - 600, center.second - 200)
        createObject("belferProgramming", BelferProgramming::class, center.first + 400, center.second - 50)

        card.x = center.first + 600
        card.y = center.second - 200
        card.baseY = card.y

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE
    }

    override fun earlyUpdate() {
        hud.updatePos()
    }

    override fun update() {
        val mission = missionManager.getMission("1")
        if (mission != null && !mission.done && !card.isEnabled()) {
            card.enable()
        }

        if (card.isEnabled() && ((mission == null || mission.done) || playerEquipment.isCardPicked)) {
            card.disable()
        }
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