package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer
import java.awt.Cursor
import kotlin.concurrent.thread

class SkillTreeBtn(name: String, scene: GameScene) : GameObject(name, scene) {
    private var isHovering = false
    private val transitionSteps = 50
    private val transitionDelay = 4L
    var method: () -> Unit = {}

    init {
        sprite.set(
            "/ui/SkillTree/sprites/button.png",
            35,
            35,
            401,
        )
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
        isHovering = true
        soundMixer.playButtonHoverSound()
        thread(start = true) {
            for (i in 0..transitionSteps) {
                if (!isHovering) break
                val progress = i / transitionSteps.toFloat()
                sprite.opacity =1f - (0.7f * progress)
                Thread.sleep(transitionDelay)
            }
        }
    }

    override fun onMouseLeave() {
        gameCanvas.setNewCursor(Cursor.getDefaultCursor())
        isHovering = false
        thread(start = true) {
            for (i in 0..transitionSteps) {
                if (isHovering) break

                val progress = i / transitionSteps.toFloat()
                sprite.opacity = 0.7f + (0.3f * progress)
                Thread.sleep(transitionDelay)
            }
        }
    }
}