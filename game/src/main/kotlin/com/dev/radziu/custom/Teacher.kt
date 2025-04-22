package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.services.Mission
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.missionManager

open class Teacher(name: String, scene: GameScene): GameObject(name, scene) {
    internal var player: Player? = null
    val minMaxPairs = listOf(
        30 to 50,
        50 to 80,
        80 to 100,
    )

    internal var speakModule = SpeakModule(this)
    var examText = ""

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }
    }

    fun iterateMissions(current: Int, missions: List<Triple<Mission?, String, Mission?>>) {
        missions.zip(minMaxPairs).forEach { (missionData, minMax) ->
            val (mission, examType, nextMission) = missionData
            val (min, max) = minMax
            if (mission != null && canOpenDialogForMission(mission)) {
                checkExam(examType, current, min, max, mission, nextMission)
                return
            } else {
                examText = ""
            }
        }

        speakModule.stopSpeak()
    }

    fun canOpenDialogForMission(mission: Mission?): Boolean {
        if (mission == null || mission.done) return false
        return getDistanceTo(player!!) <= 200
    }

    fun checkExam(examType: String, current: Int, min: Int, max: Int, currentMission: Mission, nextMission: Mission?) {
        if (learningManager.getExamResult(examType).first) {
            speakModule.stopSpeak()
            examText = ""
            return
        }

        if (current >= min) {
            val currentText = "${i18n.T("unique.teacher_start_exam")} $current/($min - $max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText)
            }
            if (inputManager.onPress(input.action)) {
                speakModule.stopSpeak()
                learningManager.passExam(examType, min, max)
                missionManager.setMissionAsDone(currentMission.id)
                if (nextMission != null) {
                    missionManager.addMission(nextMission)
                }
            }
        } else {
            val currentText = "${i18n.T("unique.teacher_no_exam")} $current/($min-$max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText)
            }
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}