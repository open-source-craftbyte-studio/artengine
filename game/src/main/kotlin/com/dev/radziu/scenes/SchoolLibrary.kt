package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD

const val SCHOOL_LIBRARY = "school_library_scene"

@Suppress("unused")
class SchoolLibrary : GameScene(SCHOOL_LIBRARY) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private val player = createObject(PLAYER_OBJECT, Player::class)
    private val hud = createObject("HUD", HUD::class)
    private val door = createObject("door", SchoolDoor::class)
    private val board = createObject("designBoard", DesignBoard::class)
    private val book = createObject("book", Book::class)

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/schoolBG.png"

        val center = mainCamera.getCenterPoint()

        board.x = center.first - 400
        board.y = center.second - 100
        board.baseY = board.y

        book.x = center.first + 400
        book.y = center.second - 100
        book.baseY = book.y

        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE

        val positions = listOf(800.0, 600.0, 400.0, 200.0, 0.0, -200.0, -400.0, -600.0, -800.0)
        positions.forEachIndexed { index, x ->
            val bookshelf = createObject("bookshelf${index + 1}", StaticObject::class)
            bookshelf.loadSprite("/static/bookshelf.png", 100, 100)
            bookshelf.setAtCenterOfPoint(center.first + x, center.second - 400)
        }

        val dock = createObject("dock", StaticObject::class)
        dock.loadSprite("/static/dock.png", 320, 200)
        dock.setAtCenterOfPoint(center.first - 600, center.second + 100)


        val table = createObject("table", StaticObject::class)
        table.loadSprite("/static/table.png", 200, 200)
        table.setAtCenterOfPoint(center.first + 100, center.second)

        val table1 = createObject("table", StaticObject::class)
        table1.loadSprite("/static/table.png", 200, 200)
        table1.setAtCenterOfPoint(center.first + 400, center.second)

    }

    override fun earlyUpdate() {
        hud.updatePos()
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