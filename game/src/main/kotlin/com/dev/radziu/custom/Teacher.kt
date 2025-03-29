package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.SpeechBubble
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

    internal var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubble${name}",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    var examText = ""

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0
    }

    override fun onEnable() {
        speechBubble.setAtTopOfPoint(x + 20, y)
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

    fun checkExam(examType: String, current: Int, min: Int, max: Int, currentMission: Mission, nextMission: Mission?) {
        if (learningManager.getExamResult(examType).first) {
            stopSpeak()
            examText = ""
            return
        }

        if (current >= min) {
            val currentText = "Press F to start exam: $current/($min - $max)"
            if (examText != currentText) {
                examText = currentText
                speak(examText)
            }
            if (inputManager.onPress(KEY._F)) {
                stopSpeak()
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
                speak(examText)
            }
        }
    }

    fun defaultText(defaultText: String) {
        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
            speak(defaultText)
        } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            stopSpeak()
        }
    }

    fun speak(content: String) {
        speechBubble.text.text = content
        speechBubble.enable()
        isSpeechBubbleActive = true
    }

    fun stopSpeak() {
        speechBubble.disable()
        isSpeechBubbleActive = false
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}