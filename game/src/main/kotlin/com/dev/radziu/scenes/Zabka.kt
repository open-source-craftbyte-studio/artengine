package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.Player
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.StaticObject
import main.kotlin.com.dev.radziu.objects.ZabkaEmployee
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard
import java.util.Timer
import java.util.TimerTask

const val ZABKA_SCENE = "zabka_scene"

@Suppress("unused")
class Zabka : GameScene(ZABKA_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)

    private var shelf0 = createObject("shelf0", GameObject::class)
    private var shelf1 = createObject("shelf1", GameObject::class)
    private var shelf2 = createObject("shelf2", GameObject::class)
    private var shelf3 = createObject("shelf3", GameObject::class)
    private var shelf4 = createObject("shelf4", GameObject::class)
    private var shelf5 = createObject("shelf5", GameObject::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/frogBG.png"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)

        createObject("employee", ZabkaEmployee::class, 200.0, 500.0)
        createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)

        val door = createObject("Door", Door::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)

        shelf0.sprite.set(
            "/objects/shelf1.png",
            200,
            200,
            1,
        )
        shelf1.sprite.set(
            "/objects/shelf2.png",
            200,
            200,
            1,
        )
        shelf2.sprite.set(
            "/objects/shelf1.png",
            200,
            200,
            1,
        )
        shelf3.sprite.set(
            "/objects/shelf2.png",
            200,
            200,
            1,
        )
        shelf4.sprite.set(
            "/objects/shelf1.png",
            200,
            200,
            1,
        )
        shelf5.sprite.set(
            "/objects/shelf2.png",
            200,
            200,
            1,
        )

        shelf0.setAtCenterOfPoint(center.first - 600, center.second - 400)
        shelf0.physics.enabled = true
        shelf0.physics.static = true
        shelf1.setAtCenterOfPoint(center.first - 350, center.second - 400)
        shelf1.physics.enabled = true
        shelf1.physics.static = true
        shelf2.setAtCenterOfPoint(center.first - 100, center.second - 400)
        shelf2.physics.enabled = true
        shelf2.physics.static = true
        shelf3.setAtCenterOfPoint(center.first + 150, center.second - 400)
        shelf3.physics.enabled = true
        shelf3.physics.static = true
        shelf4.setAtCenterOfPoint(center.first + 400, center.second - 400)
        shelf4.physics.enabled = true
        shelf4.physics.static = true
        shelf5.setAtCenterOfPoint(center.first + 650, center.second - 400)
        shelf5.physics.enabled = true
        shelf5.physics.static = true


        val chips1 = createObject("chips1", StaticObject::class)
        chips1.loadSprite("/static/chips.png", 200, 200)
        chips1.setAtCenterOfPoint(center.first, center.second)

        val chips2 = createObject("chips2", StaticObject::class)
        chips2.loadSprite("/static/chips.png", 200, 200)
        chips2.setAtCenterOfPoint(center.first + 400, center.second)

        val express = createObject("express", StaticObject::class)
        express.loadSprite("/static/express.png", 200, 200)
        express.setAtCenterOfPoint(center.first - 500, center.second - 200)

        val hotdog = createObject("hotdog", StaticObject::class)
        hotdog.loadSprite("/static/hotdog.png", 200, 200)
        hotdog.setAtCenterOfPoint(center.first - 500, center.second + 200)
    }

    override fun earlyUpdate() {
        hud.updatePos()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }

        if (!isFirstTime) {
            Timer().schedule(object : TimerTask() {
                override fun run() {
                    eventManager.emit(OpenNote(i18n.T("note.shop_note")))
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