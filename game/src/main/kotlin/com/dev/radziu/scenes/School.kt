package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.managers.eventManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.custom.StaticObject
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.objects.teachers.Rector
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val SCHOOL_SCENE = "school_scene"

data class StaticBatch(
    val baseName: String,
    val size: Pair<Int, Int>,
    val xOffsets: List<Double>,
    val yOffset: Double
)

@Suppress("unused")
class School : GameScene(SCHOOL_SCENE) {
    private val player = createObject(PLAYER_OBJECT, Player::class)
    private val hud = createObject(HUD_NAME, HUD::class)
    private var isFirstTime = false
    private val rector = createObject("Rector", Rector::class)
    private var workPosition = listOf(0.0, 0.0)
    private var pausePosition = listOf(0.0, 0.0)

    override fun onInit() {
        backgroundImage = loadBackground("/scenes/backgrounds/schoolBG.png")
        val center = mainCamera.getCenterPoint()

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition() - 50,
        )

        createObject("Door", Door::class).setAtCenterOfPoint(center.first + 700, center.second + 300)
        workPosition = listOf(center.first - 550, center.second + 200)
        pausePosition = listOf(center.first - 1000, center.second + 200)

        listOf(
            Triple("Door1", SCHOOL_LIBRARY, -600.0),
            Triple("Door2", SCHOOL_GRAPHIC_LAB, -500.0),
            Triple("Door3", SCHOOL_PROGRAMMING_LAB, 500.0),
            Triple("Door4", SCHOOL_DESIGN_LAB, 600.0)
        ).forEach { (name, direction, xOffset) ->
            createObject(name, Door::class).apply {
                displayText = i18n.t("unique.$name")
                directionScene = direction
                setAtCenterOfPoint(center.first + xOffset, center.second - 300)
            }
        }

        listOf(
            StaticBatch("gips", utils.scaleToHeight(1.4f, 194, 477), listOf(-500.0, -600.0), 100.0),
            StaticBatch("bench", utils.scaleToHeight(0.4f, 311, 179), listOf(-140.0, 140.0), -286.0),
            StaticBatch("fire", utils.scaleToHeight(0.3f, 220, 353), listOf(400.0, -400.0), -300.0)
        ).forEach { batch ->
            batch.xOffsets.forEachIndexed { index, x ->
                createObject("${batch.baseName}${index + 1}", StaticObject::class).apply {
                    loadSprite("/static/${batch.baseName}.png", batch.size.first, batch.size.second)
                    setAtCenterOfPoint(center.first + x, center.second + batch.yOffset)
                }
            }
        }
        val size = utils.scaleToHeight(1.3f, 215, 368)
        createObject("coffe", StaticObject::class).apply {
            loadSprite("/static/coffe.png", size.first, size.second)
            setAtCenterOfPoint(center.first - 50.0, center.second -300.0)
            isVendingMachine = true
        }

        createObject("coffe", StaticObject::class).apply {
            loadSprite("/static/coffe.png", size.first, size.second)
            setAtCenterOfPoint(center.first + 50.0, center.second -300.0)
            isVendingMachine = true
        }
    }

    override fun onEnable() {
        if (!isFirstTime) utils.waitWithoutBlocking(500) {
            isFirstTime = true
            eventManager.emit(OpenNote(i18n.t("note.school_note")))
        }

        val targetCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workPosition
        rector.setAtCenterOfPoint(targetCenter[0], targetCenter[1])
        hud.enable()
    }

    override fun onDisable() {
        hud.disable()
    }

    override fun update() {
        val targetCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workPosition

        utils.moveWithSpeedToCenter(
            rector,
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