package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import main.kotlin.com.dev.radziu.services.saveManager
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

const val TRANSITION_BOARD_OBJECT = "transition_board_object"

class TransitionBoard(name: String, scene: GameScene) : GameObject(name, scene) {
    val textObject = assignedGameScene.createObject("transitionBoardText", GameObject::class)
    var mainText = ""

    init {
        sprite.set(
            "/ui/TransitionBoard/sprites/fog.jpg",
            2000,
            1300,
            410,
        )

        textObject.type = GameObjectType.TEXT
        textObject.text.set(
            "",
            350,
            24,
            Color.WHITE,
            BasicStroke(24f),
            loadFont("/fonts/PS2P.ttf", Font.PLAIN, 24),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            411
        )
        textObject.disable()
    }

    override fun earlyUpdate() {
        val center = assignedGameScene.mainCamera.getCenterPoint()
        setAtCenterOfPoint(
            center.first,
            center.second,
        )

        textObject.setAtCenterOfPoint(
            center.first,
            center.second,
        )
    }

    var fadeTracker = false
    fun fadeInTransition(displayedText: String,  onComplete: () -> Unit) {
        textObject.enable()
        mainText = displayedText

        fadeTracker = true
        Thread {
            var dotCount = 0
            while (fadeTracker) {
                val currentText = mainText + ".".repeat(dotCount)
                textObject.text.text = currentText

                dotCount = (dotCount + 1) % 4

                Thread.sleep(1000)
            }
        }.start()


        Thread {
            val steps = 60
            val interval: Long = 1000 / steps.toLong()
            val opacityDelta = (1f - 0f) / steps

            for (i in 0 until steps) {
                sprite.opacity = (0f + opacityDelta * i).coerceIn(0f, 1f)
                textObject.text.opacity = (0f + opacityDelta * i).coerceIn(0f, 1f)
                Thread.sleep(interval)
            }

            sprite.opacity = 1f
            textObject.text.opacity = 1f
            onComplete()
        }.start()
    }

    fun fadeOutTransition(onComplete: () -> Unit) {
        Thread {
            val steps = 60
            val interval: Long = 1000 / steps.toLong()
            val opacityDelta = (0f - 1f) / steps

            for (i in 0 until steps) {
                sprite.opacity = (1f + opacityDelta * i).coerceIn(0f, 1f)
                textObject.text.opacity = (1f + opacityDelta * i).coerceIn(0f, 1f)
                Thread.sleep(interval)
            }

            sprite.opacity = 0f
            textObject.text.opacity = 0f
            textObject.disable()
            fadeTracker = false
            onComplete()
        }.start()
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}

