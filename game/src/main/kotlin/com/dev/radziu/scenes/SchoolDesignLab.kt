package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.objects.PC
import main.kotlin.com.dev.radziu.objects.PC_STRING
import main.kotlin.com.dev.radziu.objects.kids.Alex
import main.kotlin.com.dev.radziu.objects.teachers.BelferDesign
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils

const val SCHOOL_DESIGN_LAB = "school_design_scene"

@Suppress("unused")
class SchoolDesignLab : GameScene(SCHOOL_DESIGN_LAB) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var hud = createObject(HUD_NAME, HUD::class)
    private var teacher = createObject("teacher", BelferDesign::class)
    private var alex = createObject("alex", Alex::class)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            Triple("/static/skeleton.png", utils.scaleToHeight(1.2f, 145, 464), Pair(-500.0, -300.0)),
        )

        val center = mainCamera.getCenterPoint()
        val pc = createObject(PC_STRING, PC::class, center.first + -750.0 - 40, center.second - 230)
        pc.firstMissionId = "8"
        pc.secondMissionId = "9"
        pc.i18nPrefix = "pcd"

        teacher.setAtCenterOfPoint(center.first + 600, center.second - 200)
        alex.setAtCenterOfPoint(center.first - 140, center.second - 30)
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    override fun update() {
        if (timeManager.hour in 8..16) {
            if (!teacher.isEnabled()) teacher.enable()
            if (!alex.isEnabled()) alex.enable()
        } else {
            if (teacher.isEnabled()) teacher.disable()
            if (alex.isEnabled()) alex.disable()
        }
    }

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}