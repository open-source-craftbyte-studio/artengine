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
import main.kotlin.com.dev.radziu.utils.utils

const val ZABKA_SCENE = "zabka_scene"

@Suppress("unused")
class Zabka : GameScene(ZABKA_SCENE) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject("HUD", HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/frogBG.png"
        val center = mainCamera.getCenterPoint()

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition(),
        )

        createObject("employee", ZabkaEmployee::class, 200.0, 500.0)
        createObject("Door", Door::class).setAtCenterOfPoint(center.first + 700, center.second + 300)
        createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)

        val shelfData = listOf(
            Triple("shelf0", "/objects/shelf1.png", -600.0),
            Triple("shelf1", "/objects/shelf2.png", -350.0),
            Triple("shelf2", "/objects/shelf1.png", -100.0),
            Triple("shelf3", "/objects/shelf2.png", 150.0),
            Triple("shelf4", "/objects/shelf1.png", 400.0),
            Triple("shelf5", "/objects/shelf2.png", 650.0),
        )

        shelfData.forEach { (name, sprite, xOffset) ->
            createObject(name, GameObject::class).apply {
                val size = utils.scaleToHeight(1.4f, 439, 403)
                this.sprite.set(sprite, size.first, size.second, 1)
                setAtCenterOfPoint(center.first + xOffset, center.second - 400)
                physics.enabled = true
                physics.static = true
            }
        }

        val staticObjects = listOf(
            Triple("/static/chips.png", utils.scaleToHeight(1.7f, 380, 491), Pair(0.0, 0.0)),
            Triple("/static/chips.png", utils.scaleToHeight(1.7f, 380, 491), Pair(400.0, 0.0)),
            Triple("/static/express.png", utils.scaleToHeight(1.3f, 409, 444), Pair(-500.0, -200.0)),
            Triple("/static/hotdog.png", utils.scaleToHeight(1.3f, 429, 500), Pair(-500.0, 200.0)),
        )

        staticObjects.forEach { (sprite, size, offset) ->
            createObject("${sprite}_${size.first}_${size.second}", StaticObject::class).apply {
                loadSprite(sprite, size.first, size.second)
                setAtCenterOfPoint(center.first + offset.first, center.second + offset.second)
            }
        }
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }

        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.T("note.shop_note")))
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