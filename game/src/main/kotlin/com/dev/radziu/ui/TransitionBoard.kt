package main.kotlin.com.dev.radziu.ui

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

class TransitionBoard(name: String, scene: GameScene) : GameObject(name, scene) {
    val textObject = assignedGameScene.createObject("transitionBoardText", GameObject::class)

    init {
        sprite.set(
            "/ui/TransitionBoard/sprites/sprite.jpg",
            2000,
            1300,
            400,
        )
        sprite.opacity = 1f

        textObject.type = GameObjectType.TEXT
        textObject.text.set(
            "",
            200,
            24,
            Color.WHITE,
            BasicStroke(24f),
            Font("Arial", Font.BOLD, 24),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            401
        )
        textObject.text.opacity = 1f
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

    fun fadeInTransition(displayedText: String,  onComplete: () -> Unit) {
        textObject.enable()
        textObject.text.text = displayedText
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
            onComplete()
        }.start()
    }
}

