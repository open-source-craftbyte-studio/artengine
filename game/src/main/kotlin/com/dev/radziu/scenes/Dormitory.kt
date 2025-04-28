package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.peoples.Player
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Bed
import main.kotlin.com.dev.radziu.objects.Desk
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.custom.StaticObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val DORMITORY_SCENE = "dormitory_scene"

@Suppress("unused")
class Dormitory : GameScene(DORMITORY_SCENE) {
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject(HUD_NAME, HUD::class)
    private var isFirstTime = false

    override fun onInit() {
        backgroundImage = loadBackground("/scenes/backgrounds/dormitoryBG.png")

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition() -50,
        )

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
        )

        staticObjects.forEach { (name, size, offset) ->
            createObject("${name}_${offset.first}_${offset.second}", StaticObject::class).apply {
                loadSprite("/static/$name.png", size.first, size.second)
                setAtCenterOfPoint(center.first + offset.first, center.second + offset.second)
            }
        }

        val size = utils.scaleToHeight(0.6f, 308, 303)
        createObject("fridge", StaticObject::class).apply {
            loadSprite("/static/fridge.png", size.first, size.second)
            setAtCenterOfPoint(center.first, center.second -300.0)
            isFridge = true
        }
    }

    override fun onEnable() {
        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.t("note.dormitory_note")))
            isFirstTime = true
        }

        hud.enable()
    }

    override fun onDisable() {
        hud.disable()
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "scenes.${name}.isFirstTime") == "true"
    }
}