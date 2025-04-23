package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.StaticObject
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.objects.pickable.Book
import main.kotlin.com.dev.radziu.objects.pickable.DesignBoard
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val SCHOOL_LIBRARY = "school_library_scene"

@Suppress("unused")
class SchoolLibrary : GameScene(SCHOOL_LIBRARY) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private val player = createObject(PLAYER_OBJECT, Player::class)
    private val hud = createObject(HUD_NAME, HUD::class)
    private val door = createObject("door", SchoolDoor::class)
    private val board = createObject("designBoard", DesignBoard::class)
    private val book = createObject("book", Book::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            mainCamera.getTopPosition() + 100,
            mainCamera.getBottomPosition(),
            mainCamera.getLeftPosition(),
            mainCamera.getRightPosition() -50,
        )

        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE

        val bookshelfSize = utils.scaleToHeight(1.2f, 382, 475)
        utils.generatePositionsBetween(9, 800.0, -800.0, 0f).forEachIndexed { index, x ->
            createObject("bookshelf${index + 1}", StaticObject::class).apply {
                loadSprite("/static/bookshelf.png", bookshelfSize.first, bookshelfSize.second)
                setAtCenterOfPoint(center.first + x, center.second - 400)
            }
        }

        createObject("dock", StaticObject::class).apply {
            val size = utils.scaleToHeight(2f, 406, 328)
            loadSprite("/static/dock.png", size.first, size.second)
            setAtCenterOfPoint(center.first - 600, center.second + 100)
        }

        val tableSize = utils.scaleToHeight(2f, 500, 500)
        listOf(100.0, 400.0).forEachIndexed { index, x ->
            createObject("table${index + 1}", StaticObject::class).apply {
                loadSprite("/static/table.png", tableSize.first, tableSize.second)
                setAtCenterOfPoint(center.first + x, center.second)
            }
        }

        board.x = center.first - 400
        board.y = center.second - 100
        board.baseY = board.y

        book.x = center.first + 400
        book.y = center.second - 100
        book.baseY = book.y
    }

    override fun update() {
        val mission7 = missionManager.getMission("7")
        if (mission7 != null && !mission7.done && !board.isEnabled()) {
            board.enable()
        }
        if (board.isEnabled() && ((mission7 == null || mission7.done) || playerEquipment.isDesignBoardPicked)) {
            board.disable()
        }

        val mission4 = missionManager.getMission("4")
        if (mission4 != null && !mission4.done && !book.isEnabled()) {
            book.enable()
        }

        if (book.isEnabled() && ((mission4 == null || mission4.done) || playerEquipment.isBookPicked)) {
            book.disable()
        }
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}