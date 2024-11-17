package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import main.kotlin.com.dev.radziu.services.playerEquipment
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

class MoneyDisplay(name: String, scene: GameScene) : GameObject(name, scene) {
    init {
        type = GameObjectType.TEXT
        text.set(
            "Money: ",
            200,
            24,
            Color.BLUE,
            BasicStroke(24f),
            Font("Arial", Font.BOLD, 24),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.LEFT,
            VerticalAlignment.TOP,
            4
        )
    }

    override fun earlyUpdate() {
        setAtBottomRightCorner(
            assignedGameScene.mainCamera.getLeftPosition() + 20,
            assignedGameScene.mainCamera.getTopPosition() + 44,
        )
    }

    override fun update() {
        text.text = "Money: ${playerEquipment.cash}"
    }
}

