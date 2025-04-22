package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils
import kotlin.reflect.KClass

const val SCHOOL_PROGRAMMING_LAB = "school_programming_scene"

@Suppress("unused")
class SchoolProgrammingLab : GameScene(SCHOOL_PROGRAMMING_LAB) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private val hud = createObject(HUD_NAME, HUD::class)
    private val card = createObject("card", Card::class)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            Triple("/static/server.png", utils.scaleToHeight(1.2f, 365, 455), Pair(-500.0, -300.0)),
            ProgrammingPC::class as KClass<GameObject>
        )

        val center = mainCamera.getCenterPoint()
        createObject("belferProgramming", BelferProgramming::class, center.first + 700, center.second - 230)
        createObject("dorian", Dorian::class, center.first -140.0, center.second - 60.0)

        card.x = center.first + 350
        card.y = center.second - 200
        card.baseY = card.y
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

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}