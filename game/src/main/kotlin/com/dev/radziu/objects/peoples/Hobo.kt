package main.kotlin.com.dev.radziu.objects.peoples

import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.PopupMessage
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.services.*
import main.kotlin.com.dev.radziu.utils.config

class Hobo(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private val speakModule = SpeakModule(this)
    private var cheatCode = ""
    private var buffer = ""
    private var shift = false
    private var paid = false
    private var received = false

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/hobo.png",
            62,
            109,
            4,
        )
    }

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)

        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (shift && !received) {
            updateBuffer()
            if (!paid) {
                if (getDistanceTo(player!!) <= 200.0) {
                    speakModule.speak(i18n.t("${i18n.t("unique.hobo_request")} $${config.hoboPrice}"))

                    if (inputManager.onPress(input.action)) {
                        if (playerEquipment.cash >= config.hoboPrice) {
                            playerEquipment.spendCash(config.hoboPrice)
                            speakModule.stopSpeak()
                            paid = true
                        } else {
                            player?.spawnSpeechBubble(i18n.t("unique.hobo_response"))
                        }
                    }
                } else {
                    speakModule.stopSpeak()
                }
            } else {
                speakModule.displayDefault(i18n.t("unique.hoboText") + " $cheatCode")
                if (buffer == cheatCode) {
                    speakModule.stopSpeak()
                    received = true
                    addGift()
                }
            }
        } else {
            speakModule.displayDefault(i18n.t("unique.hoboText"))
        }
    }

    fun startShift() {
        if (shift) return

        val excludedKeys = setOf('H', 'F', 'W', 'A', 'S', 'D', 'J', 'O', 'I', 'P')
        cheatCode = (1..10)
            .map { ('A'..'Z').filterNot { it in excludedKeys }.random() }
            .joinToString("")

        received = false
        buffer = ""
        paid = false
        shift = true
    }

    fun stopShift() {
        if (!shift) return

        buffer = ""
        paid = false
        shift = false
        received = true
    }

    fun updateBuffer() {
        val now = inputManager.justPressedKeys
        buffer += now.mapNotNull { code ->
            if (code in 0x41..0x5A) code.toChar() else null
        }.joinToString("")
        buffer = buffer.takeLast(10)
    }

    fun addGift() {
        playerStats.skillTree.skillPoints += 1

        val skills = listOf<() -> Unit>(
            playerStats.skillTree::levelUpEnergy,
            playerStats.skillTree::levelUpWork,
            playerStats.skillTree::levelUpLearning,
            playerStats.skillTree::levelUpProgramming,
            playerStats.skillTree::levelUpGameDesign,
            playerStats.skillTree::levelUpGraphics
        )

        val selectedSkill = skills.random()
        selectedSkill.invoke()

        eventManager.emit(PopupMessage(i18n.t("unique.hobo_dev")))
    }
}