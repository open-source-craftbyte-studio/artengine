package main.kotlin.com.dev.radziu.objects.peoples

import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.PlayerGainedLevel
import main.kotlin.com.dev.radziu.custom.PlayerLearned
import main.kotlin.com.dev.radziu.custom.PopupMessage
import main.kotlin.com.dev.radziu.custom.SpeechBubble
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.saveManager
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.math.abs

const val PLAYER_OBJECT = "player_object"

class Player(name: String, scene: GameScene) : GameObject(name, scene) {
    private var spriteObject: GameObject? = null
    private var levelUpHandler: ((PlayerGainedLevel) -> Unit)? = null
    private var learnedHandler: ((PlayerLearned) -> Unit)? = null

    private val force = 20000.0
    private val velocityCap = 30f
    private val speedMultiple = 2

    private val speechQueue = ConcurrentLinkedQueue<String>()
    private var speechThread: Thread? = null
    private var isSpeaking = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubblePlayer",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    private var up: Double = 0.0
    private var bottom: Double = 0.0
    private var left: Double = 0.0
    private var right: Double = 0.0

    override fun onInit() {
        physics.enabled = true
        physics.static = false
        physics.bounciness = 1.0
        physics.mass = 100.0
        physics.gravity = 0.0
        physics.friction = 0.3

        width = 50
        height = 4

        spriteObject = assignedGameScene.createObject("sprite", GameObject::class)
        spriteObject?.physics?.enabled = false
        spriteObject?.sprite?.set(
            "/objects/Player/sprites/human.png",
            50,
            100,
            5,
        )

        spriteObject?.animation?.addAnimation(
            "idle",
            "/objects/Player/animations/idle/idle",
            ".png",
            6,
            3,
        )

        spriteObject?.animation?.addAnimation(
            "walk_r",
            "/objects/Player/animations/walk_r/walk_r",
            ".png",
            12,
            18,
        )

        spriteObject?.animation?.addAnimation(
            "walk_l",
            "/objects/Player/animations/walk_l/walk_l",
            ".png",
            12,
            18,
        )

        spriteObject?.animation?.addAnimation(
            "walk_b",
            "/objects/Player/animations/walk_b/walk_b",
            ".png",
            4,
            12,
        )

        spriteObject?.animation?.addAnimation(
            "walk_f",
            "/objects/Player/animations/walk_f/walk_f",
            ".png",
            4,
            12,
        )

        spriteObject?.animation?.playAnimation("idle")
    }

    override fun onEnable() {
        if (levelUpHandler == null) {
            levelUpHandler = { event: PlayerGainedLevel ->
                if (gameManager.currentScene == assignedGameScene.name) eventManager.emit(PopupMessage(i18n.T("unique.lvlGain") + event.newLevel))
            }
            eventManager.subscribe(PlayerGainedLevel::class.java, levelUpHandler!!)
        }

        if (learnedHandler == null) {
            learnedHandler = { event: PlayerLearned ->
                if (gameManager.currentScene == assignedGameScene.name) {
                    eventManager.emit(PopupMessage("${event.text} ${event.lvl}"))
                }
            }
            eventManager.subscribe(PlayerLearned::class.java, learnedHandler!!)
        }
    }

    override fun onDisable() {
        levelUpHandler?.let {
            eventManager.unsubscribe(PlayerGainedLevel::class.java, it)
            levelUpHandler = null
        }

        learnedHandler?.let {
            eventManager.unsubscribe(PlayerLearned::class.java, it)
            learnedHandler = null
        }
    }

    override fun earlyUpdate() {
        if (abs(physics.velocityY) > abs(physics.velocityX)) {
            if (physics.velocityY < -velocityCap) {
                playMovement("walk_b")
            } else if (physics.velocityY > velocityCap) {
                playMovement("walk_f")
            } else {
                playMovement("idle")
            }
        } else {
            if (physics.velocityX < -velocityCap) {
                playMovement("walk_l")
            } else if (physics.velocityX > velocityCap) {
                playMovement("walk_r")
            } else {
                playMovement("idle")
            }
        }

        speedAnimation()
        speechBubble.setAtTopOfPoint(x + 20, y - 80)
        spriteObject?.setAtTopOfPoint(x + width / 2, y)
    }

    override fun update() {
        if (controlManager.isBusy(assignedGameScene)) return

        var calcForce = force
        if (inputManager.isPressed(input.sprint)) {
            calcForce *= speedMultiple
        }

        if (inputManager.isPressed(input.moveForward)) {
            physics.addForce(0.0, -calcForce)
        }
        if (inputManager.isPressed(input.moveBackward)) {
            physics.addForce(0.0, calcForce)
        }
        if (inputManager.isPressed(input.moveRight)) {
            physics.addForce(calcForce, 0.0)
        }
        if (inputManager.isPressed(input.moveLeft)) {
            physics.addForce(-calcForce, 0.0)
        }

        if (y < up) y = up
        if (y > bottom) y = bottom
        if (x > right) x = right
        if (x < left) x = left

        if (inputManager.onPress(input.drinkMonster)) {
            try {
                playerEquipment.drinkMonster()
                missionManager.setMissionAsDone("10")
            } catch (_: Exception) {
                spawnSpeechBubble(i18n.T("unique.noMonsters"))
            }
        }
    }

    fun spawnSpeechBubble(bubbleText: String) {
        speechQueue.add(bubbleText)
        if (speechThread == null || !speechThread!!.isAlive) {
            isSpeaking = true
            speechThread = Thread {
                while (isSpeaking) {
                    val nextText = speechQueue.poll()
                    if (nextText != null) {
                        displaySpeechBubble(nextText)
                        Thread.sleep(500)
                    } else {
                        isSpeaking = false
                    }
                }
            }.apply { start() }
        }
    }

    fun speak(content: String) {
        speechBubble.text.text = content
        speechBubble.enable()
    }

    fun stopSpeak() {
        speechBubble.disable()
    }

    private fun displaySpeechBubble(bubbleText: String) {
        speechBubble.text.text = bubbleText
        speechBubble.enable()
        Thread.sleep(2000)
        speechBubble.disable()
    }

    private fun playMovement(animationName: String) {
        if (spriteObject?.animation?.currentPlayedAnimation?.name == animationName) return
        spriteObject?.animation?.clearAnimation()
        spriteObject?.animation?.playAnimation(animationName)
    }

    private fun speedAnimation() {
        if ((physics.velocityX < -30f || physics.velocityX > 30f) && inputManager.isPressed(input.sprint)) {
            spriteObject?.animation?.currentPlayedAnimation?.fpsRate =
                (spriteObject!!.animation.currentPlayedAnimation?.initialFpsRate ?: 0) * speedMultiple
        } else {
            spriteObject?.animation?.currentPlayedAnimation?.fpsRate = spriteObject!!.animation.currentPlayedAnimation?.initialFpsRate ?: 0
        }
    }

    fun setMoveBox(up: Double, bottom: Double, left: Double, right: Double) {
        this.up = up
        this.bottom = bottom
        this.left = left
        this.right = right
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.x", x.toString())
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.y", y.toString())
    }

    fun load(fileName: String, prefix: String) {
        x = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.x")?.toDouble() ?: 0.0
        y = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.y")?.toDouble() ?: 0.0
    }
}