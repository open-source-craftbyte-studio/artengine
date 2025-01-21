package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager

class Clock(name: String, scene: GameScene) : GameObject(name, scene) {
    var clock: TextHUD? = null
    var calendar: TextHUD? = null

    init {
        sprite.set(
            "/ui/Clock/sprites/sprite.png",
            288,
            78,
            400,
        )
        clock = assignedGameScene.createObject("clock", TextHUD::class)
        clock?.set("${timeManager.getDayOfWeek()} ${timeManager.getTime()}", HorizontalAlignment.CENTER )
        calendar = assignedGameScene.createObject("calendar", TextHUD::class)
        calendar?.set(timeManager.getDate(), HorizontalAlignment.CENTER )
    }

    override fun update() {
        clock?.textUpdate("${timeManager.getDayOfWeek()} ${timeManager.getTime()}")
        calendar?.textUpdate(timeManager.getDate())
    }

    fun updatePos() {
        setAtBottomLeftCorner(
            assignedGameScene.mainCamera.getRightPosition() - 20,
            assignedGameScene.mainCamera.getTopPosition() + 20,
        )

        val centerX = x + width / 2
        val centerY = y + height / 2

        clock?.setAtCenterOfPoint(
            centerX,
            centerY - 3,
        )

        calendar?.setAtCenterOfPoint(
            centerX,
            centerY + 17,
        )
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}

