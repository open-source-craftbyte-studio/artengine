package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.objects.peoples.Player
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.Door
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.custom.StaticObject
import main.kotlin.com.dev.radziu.objects.peoples.Employee
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val ZABKA_SCENE = "zabka_scene"

@Suppress("unused")
class Zabka : GameScene(ZABKA_SCENE) {
    private var player = createObject(PLAYER_OBJECT, Player::class)
    private var hud = createObject(HUD_NAME, HUD::class)
    private var isFirstTime = false
    private var employee = createObject("employee", Employee::class, 200.0, 500.0)
    private var workPosition = listOf(0.0, 0.0)
    private var pausePosition = listOf(0.0, 0.0)

    override fun onInit() {
        backgroundImage = loadBackground("/scenes/backgrounds/frogBG.png")
        val center = mainCamera.getCenterPoint()

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition() -50,
        )

        createObject("Door", Door::class).setAtCenterOfPoint(center.first + 700, center.second + 300)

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

        workPosition = listOf(200.0, 500.0)
        pausePosition = listOf(-400.0, 500.0)

        val staticObjects = listOf(
            Triple("/static/chips.png", utils.scaleToHeight(1.7f, 380, 491), Pair(0.0, 0.0)),
            Triple("/static/chips.png", utils.scaleToHeight(1.7f, 380, 491), Pair(400.0, 0.0)),
            Triple("/static/express.png", utils.scaleToHeight(1.3f, 409, 444), Pair(-500.0, -200.0)),
        )

        val size = utils.scaleToHeight(1.3f, 429, 500)
        createObject("hotdog", StaticObject::class).apply {
            loadSprite("/static/hotdog.png", size.first, size.second)
            setAtCenterOfPoint(center.first - 500.0, center.second + 200.0)
            isFridge = true
        }

        staticObjects.forEach { (sprite, size, offset) ->
            createObject("${sprite}_${size.first}_${size.second}", StaticObject::class).apply {
                loadSprite(sprite, size.first, size.second)
                setAtCenterOfPoint(center.first + offset.first, center.second + offset.second)
            }
        }
    }

    override fun onEnable() {
        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            eventManager.emit(OpenNote(i18n.t("note.shop_note")))
            isFirstTime = true
        }

        val targetCenter = if (timeManager.hour in 6..22) workPosition else pausePosition
        employee.setAtCenterOfPoint(targetCenter[0], targetCenter[1])
        hud.enable()
    }

    override fun onDisable() {
        hud.disable()
    }

    override fun update() {
        val targetCenter = if (timeManager.hour in 6..22) workPosition else pausePosition
        utils.moveWithSpeedToCenter(
            employee,
            targetCenter[0],
            targetCenter[1],
            200.0,
        )
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scenes.${name}.isFirstTime", isFirstTime.toString())
    }

    fun load(fileName: String) {
        isFirstTime = saveManager.loadData(fileName, "scenes.${name}.isFirstTime") == "true"
    }
}