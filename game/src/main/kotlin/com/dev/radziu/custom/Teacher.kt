package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.Mission
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.utils.config

open class Teacher(name: String, scene: GameScene): GameObject(name, scene) {
    internal val speakModule = SpeakModule(this)
    private var player: Player? = null

    val minMaxPairs = config.minMaxExamThresholds
    var examText = ""

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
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
            val currentText = "${i18n.t("unique.teacher_start_exam")} $current/($min - $max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText)
            }
            if (inputManager.onPress(input.action)) {
                speakModule.stopSpeak()
                learningManager.passExam(examType, min, max)
                missionManager.setMissionAsDone(currentMission.id)
                soundMixer.playExamSound()
                if (nextMission != null) {
                    missionManager.addMission(nextMission)
                }
            }
        } else {
            val currentText = "${i18n.t("unique.teacher_no_exam")} $current/($min - $max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText)
            }
        }
    }
}