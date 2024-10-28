package lib.graphics

import lib.managers.cameraManager
import java.awt.*
import javax.swing.*

var gameCanvas: GameCanvas = GameCanvas()

class GameCanvas : JPanel() {
    override fun paintComponent(graphics: Graphics) {
        super.paintComponent(graphics)

        graphics.color = Color.LIGHT_GRAY
        graphics.fillRect(0, 0, width, height)

        cameraManager.gameCameras.forEach { camera ->
            camera.getGameScene()?.takeIf { camera.getEnabled() && it.enabled }
                ?.gameObjects
                ?.sortedBy { it.zIndex }
                ?.forEach { gameObject ->
                    if (gameObject.isEnabled()) {
                        graphics.translate(-camera.x, -camera.y)
                        gameObject.draw(graphics)
                        graphics.translate(camera.x, camera.y)
                    }
                }
        }
    }

    override fun getPreferredSize(): Dimension {
        return Dimension(800, 600)
    }
}