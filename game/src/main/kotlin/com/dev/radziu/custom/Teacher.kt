package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.services.Mission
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
            }
        }
    }

    fun canOpenDialogForMission(mission: Mission?): Boolean {
        if (mission == null || mission.done) return false
        return getDistanceTo(player!!) <= 200
    }

    // todo i18n
    // todo bug cant go twice -> default is always play
    fun checkExam(examType: String, current: Int, min: Int, max: Int, currentMission: Mission, nextMission: Mission?) {
        if (learningManager.getExamResult(examType).first) {
            speakModule.stopSpeak(true)
            examText = ""
            return
        }

        if (current >= min) {
            val currentText = "Press F to start exam: $current/($min - $max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText, true)
            }
            if (inputManager.onPress(KEY._F)) {
                speakModule.stopSpeak(true)
                learningManager.passExam(examType, min, max)
                missionManager.setMissionAsDone(currentMission.id)
                if (nextMission != null) {
                    missionManager.addMission(nextMission)
                }
            }
        } else {
            val currentText = "You don't have enough knowledge: $current/($min-$max)"
            if (examText != currentText) {
                examText = currentText
                speakModule.speak(examText, true)
            }
        }
    }

    fun defaultText(defaultText: String) {
        if (getDistanceTo(player!!) <= 200 && !speakModule.isSpeechBubbleActive) {
            speakModule.speak(defaultText)
        } else if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            speakModule.stopSpeak()
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}