package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.utils.config

const val PC_STRING = "PC"

class PC(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
    private var player: Player? = null

    var condition1 = false
    var condition2 = false

    var firstMissionId: String = "0"
    var secondMissionId: String = "0"
    var i18nPrefix: String = "pcd"

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/pc.png",
            100,
            100,
            4,
        )
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (controlManager.isBusy(assignedGameScene)) return

        val distance = getDistanceTo(player!!)
        val isInRange = distance <= 200

        val skillCap = when (i18nPrefix) {
            "pcd" -> playerStats.skillTree.gameDesignLvl
            "pcp" -> playerStats.skillTree.programmingLvl
            "pc" -> playerStats.skillTree.graphicsLvl
            else -> 0
        }

        when {
            skillCap >= config.pcMission2RequiredLvl -> mission2(distance, isInRange)
            skillCap >= config.pcMission1RequiredLvl -> mission1(distance, isInRange)
            else -> beforeFirstMission(isInRange)
        }
    }

    private fun mission2(distance: Double, isInRange: Boolean) {
        val second = missionManager.getMission(secondMissionId)

        if (inputManager.onPress(input.action) && distance < 200 && !condition2) {
            condition2 = true
            soundMixer.playPcSound()
            speakModule.stopSpeak()
        }

        if (isInRange && !speakModule.isSpeechBubbleActive) {
            if (second != null && !second.done && !condition2) {
                speakModule.speak(i18n.t("unique.${i18nPrefix}_secund"))
            }
        } else {
            stopIfSpeakingAndOutOfRange()
        }
    }

    private fun mission1(distance: Double, isInRange: Boolean) {
        val first = missionManager.getMission(firstMissionId)
        val second = missionManager.getMission(secondMissionId)

        if (inputManager.onPress(input.action) && distance < 200 && !condition1) {
            condition1 = true
            soundMixer.playPcSound()
            speakModule.stopSpeak()
        }

        if (isInRange && !speakModule.isSpeechBubbleActive) {
            when {
                first != null && !first.done && !condition1 ->
                    speakModule.speak(i18n.t("unique.${i18nPrefix}_first"))

                second != null && !second.done && condition1 ->
                    speakModule.speak(i18n.t("unique.${i18nPrefix}_req_lvl_13"))
            }
        } else {
            stopIfSpeakingAndOutOfRange()
        }
    }

    private fun beforeFirstMission(isInRange: Boolean) {
        val first = missionManager.getMission(firstMissionId)

        if (isInRange && !speakModule.isSpeechBubbleActive) {
            if (first != null && !first.done) {
                speakModule.speak(i18n.t("unique.${i18nPrefix}_req_lvl_7"))
            }
        } else {
            stopIfSpeakingAndOutOfRange()
        }
    }

    private fun stopIfSpeakingAndOutOfRange() {
        if (speakModule.isSpeechBubbleActive && getDistanceTo(player!!) <= 200) {
            speakModule.stopSpeak()
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}_${i18nPrefix}.condition1", condition1.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}_${i18nPrefix}.condition2", condition2.toString())
    }

    fun load(fileName: String, prefix: String) {
        condition1 = saveManager.loadData(fileName, "${prefix}.game_objects.${name}_${i18nPrefix}.condition1") == "true"
        condition2 = saveManager.loadData(fileName, "${prefix}.game_objects.${name}_${i18nPrefix}.condition2") == "true"
    }
}