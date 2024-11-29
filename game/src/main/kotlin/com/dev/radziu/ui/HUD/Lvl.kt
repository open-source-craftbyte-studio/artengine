package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.services.playerStats

class Lvl(name: String, scene: GameScene) : GameObject(name, scene) {
    var lvl: TextHUD? = null
    var experience: TextHUD? = null
    var skillPoints: TextHUD? = null

    init {
        sprite.set(
            "/ui/Clock/sprites/sprite.png",
            288,
            100,
            400,
        )

        lvl = assignedGameScene.createObject("lvl", TextHUD::class)
        lvl?.set("LVL: ${playerStats.level}", HorizontalAlignment.LEFT )
        experience = assignedGameScene.createObject("exp", TextHUD::class)
        experience?.set("EXP: ${playerStats.currentExp}/${playerStats.neededExp}", HorizontalAlignment.LEFT )
        skillPoints = assignedGameScene.createObject("skill", TextHUD::class)
        skillPoints?.set("Free SP: ${playerStats.skillTree.skillPoints}}", HorizontalAlignment.LEFT )
    }

    override fun update() {
        lvl?.textUpdate("LVL: ${playerStats.level}")
        experience?.textUpdate("EXP: ${playerStats.currentExp}/${playerStats.neededExp}")
        skillPoints?.textUpdate("Free SP: ${playerStats.skillTree.skillPoints}")
    }

    fun updatePos() {
        setAtTopRightCorner(
            assignedGameScene.mainCamera.getLeftPosition() + 20,
            assignedGameScene.mainCamera.getBottomPosition() - 120,
        )

        val centerX = x + width / 2
        val centerY = y + height / 2

        lvl?.setAtCenterOfPoint(
            centerX,
            centerY - 12,
        )

        experience?.setAtCenterOfPoint(
            centerX,
            centerY + 8,
        )

        skillPoints?.setAtCenterOfPoint(
            centerX,
            centerY + 28,
        )
    }
}

