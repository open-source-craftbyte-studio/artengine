package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.game
import com.dev.radziu.managers.eventManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.custom.PopupMessage
import main.kotlin.com.dev.radziu.services.soundMixer
import java.util.concurrent.ConcurrentLinkedQueue

class Popup(name: String, scene: GameScene) : GameObject(name, scene) {
    private var popupText = assignedGameScene.createObject("popupText", TextHUD::class)
    private val messageQueue = ConcurrentLinkedQueue<String>()
    private var currentMessage: String? = null
    private var messageStartTime: Long = 0
    private var popupMessageHandler: ((PopupMessage) -> Unit)? = null
    private var isVisible = false
    private var targetX = 0.0
    private var targetY = 0.0
    private var isSlidingOut = false
    private var hideStartTime: Long = 0
    private var waitingForNextMessage = false

    private val speed = 2.5f
    private val hideDelay = 100L
    private val displayTime = 2400L
    private val slideInOffset = 600.0
    private val slideSpeed = slideInOffset * speed

    init {
        sprite.set(
            "/ui/Popup/sprites/popup.png",
            500,
            50,
            400,
        )

        popupText.set("", HorizontalAlignment.CENTER, 500, 25)
    }

    override fun onDisable() {
        messageQueue.clear()
        popupText.disable()
        popupMessageHandler?.let {
            eventManager.unsubscribe(PopupMessage::class.java, it)
            popupMessageHandler = null
        }
    }

    override fun onEnable() {
        messageQueue.clear()
        popupText.enable()
        if (popupMessageHandler == null) {
            popupMessageHandler = { event: PopupMessage ->
                if (assignedGameScene.enabled) {
                    messageQueue.offer(event.message)
                }
            }
            eventManager.subscribe(PopupMessage::class.java, popupMessageHandler!!)
        }
    }

    override fun earlyUpdate() {
        val currentTime = System.currentTimeMillis()
        targetX = assignedGameScene.mainCamera.getLeftPosition() + 10
        targetY = assignedGameScene.mainCamera.getTopPosition() + 10

        if (isVisible || isSlidingOut || waitingForNextMessage) {
            if (isVisible && currentTime - messageStartTime >= displayTime) {
                isSlidingOut = true
                isVisible = false
            }

            if (waitingForNextMessage && currentTime - hideStartTime >= hideDelay) {
                waitingForNextMessage = false
            }

            handleSlide(currentTime)
        } else if (messageQueue.isNotEmpty()) {
            soundMixer.playMessageSound()
            currentMessage = messageQueue.poll()
            popupText.textUpdate(currentMessage!!)
            isVisible = true
            isSlidingOut = false
            waitingForNextMessage = false
            messageStartTime = System.currentTimeMillis()
        } else {
            x = targetX - slideInOffset
            y = targetY
        }

        y = targetY
        val centerX = x + width / 2
        val centerY = (y + height / 2) + 8
        popupText.setAtCenterOfPoint(centerX, centerY)
    }

    fun handleSlide(currentTime: Long) {
        val moveAmount = slideSpeed * game.deltaTime

        if (isSlidingOut) {
            x = maxOf(x - moveAmount, targetX - slideInOffset)
            if (x <= targetX - slideInOffset) {
                isSlidingOut = false
                waitingForNextMessage = true
                hideStartTime = currentTime
            }
        } else if (isVisible && x < targetX) {
            x = minOf(x + moveAmount, targetX)
        } else if (isVisible){
            x = targetX
        }
    }
}