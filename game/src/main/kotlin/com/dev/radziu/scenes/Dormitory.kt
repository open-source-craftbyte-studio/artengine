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
import main.kotlin.com.dev.radziu.utils.utils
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
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition(),
        )

        createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)
        createObject("Desk", Desk::class).setAtCenterOfPoint(center.first + 700, center.second - 300)
        createObject("Door", Door::class).setAtCenterOfPoint(center.first + 700, center.second + 300)
        createObject("Bed", Bed::class).setAtCenterOfPoint(center.first - 600, center.second - 200)

        val staticObjects = listOf(
            Triple("bin", utils.scaleToHeight(0.3f, 452, 450), Pair(640.0, -280.0)),
            Triple("book", utils.scaleToHeight(1.3f, 492, 384), Pair(400.0, -300.0)),
            Triple("chair", utils.scaleToHeight(1f, 476, 467), Pair(-650.0, -60.0)),
            Triple("pizza", utils.scaleToHeight(1.5f, 497, 375), Pair(0.0, 0.0)),
            Triple("shelf", utils.scaleToHeight(0.5f, 431, 398), Pair(-750.0, -200.0)),
            Triple("wardrobe", utils.scaleToHeight(1.3f, 218, 306), Pair(-700.0, -300.0)),
            Triple("wardrobe", utils.scaleToHeight(1.3f, 218, 306), Pair(-550.0, -300.0)),
            Triple("fridge", utils.scaleToHeight(0.6f, 308, 303), Pair(-700.0, -140.0)),
        )

        staticObjects.forEach { (name, size, offset) ->
            createObject("${name}_${offset.first}_${offset.second}", StaticObject::class).apply {
                loadSprite("/static/$name.png", size.first, size.second)
                setAtCenterOfPoint(center.first + offset.first, center.second + offset.second)
            }
        }
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }

        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.T("note.dormitory_note")))
            isFirstTime = true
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