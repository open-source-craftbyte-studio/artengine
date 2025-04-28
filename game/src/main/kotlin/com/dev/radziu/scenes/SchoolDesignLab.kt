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
    private val hud = createObject(HUD_NAME, HUD::class)
    private val teacher = createObject("teacher", BelferDesign::class)
    private val student = createObject("alex", Alex::class)
    private var pausePosition = listOf(0.0, 0.0)
    private var workStudentPosition = listOf(0.0, 0.0)
    private var workTeacherPosition = listOf(0.0, 0.0)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            3,
            Triple("/static/skeleton.png", utils.scaleToHeight(1.2f, 145, 464), Pair(-500.0, -300.0)),
        )

        val center = mainCamera.getCenterPoint()
        val pc = createObject(PC_STRING, PC::class, center.first + -750.0 - 40, center.second - 230)
        pc.firstMissionId = "8"
        pc.secondMissionId = "9"
        pc.i18nPrefix = "pcd"

        workStudentPosition = listOf(center.first - 140, center.second - 30)
        workTeacherPosition = listOf(center.first + 600, center.second - 200)
        pausePosition = listOf(center.first + 1000, center.second + 1000)
    }

    override fun onEnable() {
        val targetStudentCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workStudentPosition
        val targetTeacherCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workTeacherPosition

        teacher.setAtCenterOfPoint(targetTeacherCenter[0], targetTeacherCenter[1])
        student.setAtCenterOfPoint(targetStudentCenter[0], targetStudentCenter[1])
        hud.enable()
    }

    override fun onDisable() {
        hud.disable()
    }

    override fun update() {
        val targetStudentCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workStudentPosition
        val targetTeacherCenter = if (timeManager.getDayOfWeekInt() >= 5 || timeManager.hour !in 8..16) pausePosition else workTeacherPosition

        utils.moveWithSpeedToCenter(
            student,
            targetStudentCenter[0],
            targetStudentCenter[1],
            200.0,
        )

        utils.moveWithSpeedToCenter(
            teacher,
            targetTeacherCenter[0],
            targetTeacherCenter[1],
            200.0,
        )
    }
}