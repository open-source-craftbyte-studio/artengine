package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import main.kotlin.com.dev.radziu.services.i18n

class Help(name: String, scene: GameScene) : GameObject(name, scene) {
    private val helpText = assignedGameScene.createObject("helpText", TextHUD::class)
    private val main = assignedGameScene.createObject("main", GameObject::class)

    init {
        main.sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        helpText.set(i18n.t("help.text"), HorizontalAlignment.LEFT, 500, 30)
        helpText.text.overflowStyle = TextOverflowStyle.WRAP
        helpText.height = 450

        main.disable()
        helpText.disable()
    }

    override fun onEnable() {
        main.enable()
        helpText.enable()
    }

    override fun onDisable() {
        main.disable()
        helpText.disable()
    }

    fun updatePos() {
        if (!isEnabled()) return

        val center = assignedGameScene.mainCamera.getCenterPoint()
        main.setAtCenterOfPoint(
            center.first,
            center.second,
        )

        helpText.setAtCenterOfPoint(
            center.first,
            center.second + 40,
        )
    }
}