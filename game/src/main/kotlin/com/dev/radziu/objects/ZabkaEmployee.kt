package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.*
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard

class ZabkaEmployee(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var transitionBoard: TransitionBoard? = null

    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleZabkaEmployee",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/ZabkaEmployee/sprites/sprite.png",
            60,
            100,
            4,
        )
    }

    override fun onEnable() {
        speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (transitionBoard == null) {
            transitionBoard = assignedGameScene.getGameObject(TRANSITION_BOARD_OBJECT) as TransitionBoard
            return
        }

        if (player!!.freezeLoop) return

        if (!dialogManager.usedDialogs.contains(MONSTER_MISSION)) {
            if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
                dialogManager.startDialog(MONSTER_MISSION, arrayOf(this, player as Player))
            }
            return
        }

        if (getDistanceTo(player!!) <= 200 && !isSpeechBubbleActive) {
            speak(i18n.T("unique.frogText"))
        } else if (isSpeechBubbleActive && getDistanceTo(player!!) > 200) {
            stopSpeak()
        }

        handleWork()
        handleShopping()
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

    fun handleWork() {
        if (!inputManager.onPress(KEY._P) || getDistanceTo(player!!) > 200) return

        try {
            playerStats.useEnergy(35f)
            player?.freezeLoop = true
            transitionBoard?.enable()
            transitionBoard?.fadeInTransition(i18n.T("unique.working")) {
                Thread.sleep(2000)
                playerEquipment.addCash(playerStats.skillTree.workCash)
                timeManager.skipTime(playerStats.skillTree.workTimeHours, playerStats.skillTree.workTimeMinutes)
                playerStats.addExp(playerStats.skillTree.workExp)
                transitionBoard?.fadeOutTransition {
                    player?.freezeLoop = false
                    transitionBoard?.disable()
                }
            }
        } catch (_: Exception) {
            player?.spawnSpeechBubble(i18n.T("unique.tired"))
        }
    }

    fun handleShopping() {
        if (!inputManager.onPress(KEY._F) || getDistanceTo(player!!) > 200) return

        try {
            playerEquipment.spendCash(30f)
            playerEquipment.addMonster(1)
        } catch (_: Exception) {
            player?.spawnSpeechBubble(i18n.T("unique.brokiee"))
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}