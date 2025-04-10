package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Bed
import main.kotlin.com.dev.radziu.objects.Desk
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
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

        createObject("Bed", Bed::class)
        createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)

        val desk = createObject("Desk", Desk::class)
        desk.setAtCenterOfPoint(center.first, center.second + 300)

        val door = createObject("Door", Door::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)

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