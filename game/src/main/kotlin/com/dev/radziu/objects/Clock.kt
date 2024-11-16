package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import main.kotlin.com.dev.radziu.services.timeManager
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

class Clock(name: String, scene: GameScene) : GameObject(name, scene) {
    init {
        type = GameObjectType.TEXT
        text?.set(
            "00:00",
            200,
            24,
            Color.BLACK,
            BasicStroke(24f),
            Font("Arial", Font.BOLD, 24),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.TOP,
            4
        )
    }

    override fun earlyUpdate() {
        setAtBottomLeftCorner(
            assignedGameScene.mainCamera.getRightPosition() - 20,
            assignedGameScene.mainCamera.getTopPosition() + 20,
        )
    }

    override fun update() {
        text.text = "${timeManager.getDayOfWeek()} ${timeManager.getTime()}"
    }
}

