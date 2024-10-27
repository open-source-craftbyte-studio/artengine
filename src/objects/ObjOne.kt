package objects

import com.gameEngineLib.GameObject
import com.gameEngineLib.KeyEventListener
import java.awt.Color
import java.awt.event.KeyEvent

class ObjOne(
    name: String,
    x: Int,
    y: Int,
    width: Int,
    height: Int,
    color: Color = Color.RED
): GameObject(name, x, y,  width, height, color) {

    // Called every frame, checking for movement based on key inputs
    override fun update() {
        if (KeyEventListener.isPressed(KeyEvent.VK_W)) {
            y -= 10
        }
        if (KeyEventListener.isPressed(KeyEvent.VK_S)) {
            y += 10
        }
        if (KeyEventListener.isPressed(KeyEvent.VK_D)) {
            x += 10
        }
        if (KeyEventListener.isPressed(KeyEvent.VK_A)) {
            x -= 10
        }
    }
}