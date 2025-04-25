package main.kotlin.com.dev.radziu.ui

import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import main.kotlin.com.dev.radziu.custom.Button
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer
import java.awt.Color
import java.awt.Cursor
import kotlin.concurrent.thread

class MainMenuButton(name: String, scene: GameScene) : GameObject(name, scene) {
    private var isHovering = false
    private val transitionSteps = 50
    private val transitionDelay = 4L
    private val opacity = 230
    private var textKey = ""
    var method: () -> Unit = {}

    init {
        type = GameObjectType.TEXT
        text = Button(this)
        text.zIndex = 900

        val button = text as Button

        button.borderWidth = 5
        button.fontSize = 48
        button.borderRadius = 25
        button.borderColor = Color.WHITE
        button.bgColor = Color.GRAY
        button.textColor = Color.WHITE
    }

    override fun onMouseOver() {
        gameCanvas.setNewCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR))
        if (inputManager.onMousePress(input.mouseAction)) {
            try {
                method()
                soundMixer.playButtonClickSound()
            } catch (_: Exception) {}
        }
    }

    override fun onMouseEnter() {
        val button = text as Button

        isHovering = true
        soundMixer.playButtonHoverSound()
        thread(start = true) {
            for (i in 0..transitionSteps) {
                if (!isHovering) break

                val progress = i / transitionSteps.toFloat()
                button.borderColor = interpolateColor(Color.WHITE, Color(255, 255, 255, opacity), progress)
                button.bgColor = interpolateColor(Color.GRAY, Color(128, 128, 128, opacity), progress)
                button.textColor = interpolateColor(Color.WHITE, Color(255, 255, 255, opacity), progress)
                Thread.sleep(transitionDelay)
            }
        }
    }

    override fun onMouseLeave() {
        gameCanvas.setNewCursor(Cursor.getDefaultCursor())
        val button = text as Button
        soundMixer.playButtonHoverSound()
        isHovering = false
        thread(start = true) {
            for (i in 0..transitionSteps) {
                if (isHovering) break

                val progress = i / transitionSteps.toFloat()
                button.borderColor = interpolateColor(Color(255, 255, 255, opacity), Color.WHITE, progress)
                button.bgColor = interpolateColor(Color(128, 128, 128, opacity), Color.GRAY, progress)
                button.textColor = interpolateColor(Color(255, 255, 255, opacity), Color(255, 255, 255, 200), progress)
                Thread.sleep(transitionDelay)
            }
        }
    }

    private fun interpolateColor(color1: Color, color2: Color, fraction: Float): Color {
        val r = ((1 - fraction) * color1.red + fraction * color2.red).toInt()
        val g = ((1 - fraction) * color1.green + fraction * color2.green).toInt()
        val b = ((1 - fraction) * color1.blue + fraction * color2.blue).toInt()
        val a = ((1 - fraction) * color1.alpha + fraction * color2.alpha).toInt()
        return Color(r, g, b, a)
    }

    fun setData(
        textValue: String,
        newHeight: Int,
        newWidth: Int,
        newMethod: () -> Unit
    ) {
        textKey = textValue

        val button = text as Button
        button.textValue = i18n.t(textKey)

        this.height = newHeight
        this.width = newWidth
        this.method = newMethod
    }

    fun reloadLang() {
        val button = text as Button
        button.textValue = i18n.t(textKey)
    }
}