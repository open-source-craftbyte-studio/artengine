package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.PC
import main.kotlin.com.dev.radziu.objects.PC_STRING
import main.kotlin.com.dev.radziu.objects.kids.Dorian
import main.kotlin.com.dev.radziu.objects.pickable.Card
import main.kotlin.com.dev.radziu.objects.teachers.BelferProgramming
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val SCHOOL_PROGRAMMING_LAB = "school_programming_scene"

@Suppress("unused")
class SchoolProgrammingLab : GameScene(SCHOOL_PROGRAMMING_LAB) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private val hud = createObject(HUD_NAME, HUD::class)
    private val card = createObject("card", Card::class)
    private val teacher = createObject("teacher", BelferProgramming::class)
    private val dorian = createObject("dorian", Dorian::class)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            Triple("/static/server.png", utils.scaleToHeight(1.2f, 365, 455), Pair(-500.0, -300.0)),
        )

        val center = mainCamera.getCenterPoint()
        teacher.setAtCenterOfPoint(center.first + 600, center.second - 200)
        dorian.setAtCenterOfPoint(center.first -140, center.second - 30)

        val pc = createObject(PC_STRING, PC::class, center.first + -750.0 - 40, center.second - 230)
        pc.firstMissionId = "5"
        pc.secondMissionId = "6"
        pc.i18nPrefix = "pcp"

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

        if (timeManager.hour in 8..16) {
            if (!teacher.isEnabled()) teacher.enable()
            if (!dorian.isEnabled()) dorian.enable()
        } else {
            if (teacher.isEnabled()) teacher.disable()
            if (dorian.isEnabled()) dorian.disable()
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