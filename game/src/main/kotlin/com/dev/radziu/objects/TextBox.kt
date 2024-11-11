package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.TextOverflowStyle
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

class TextBox (name: String, scene: GameScene): GameObject(name, scene) {
    var textObject : GameObject? = null

    override fun onInit() {
        sprite.set(
            "/objects/objectThree/sprites/box.png",
            50,
            50,
            1,
        )

        textObject = assignedGameScene.createObject("TextBox", GameObject::class)
        textObject?.type = GameObjectType.TEXT
        textObject?.text?.set(
            "Test123",
            200,
            200,
            Color.RED,
            BasicStroke(4f),
            Font("Arial", Font.PLAIN, 16),
            TextOverflowStyle.TRUNCATE,
            4
        )
    }

    override fun earlyUpdate() {
        textObject?.x = x
        textObject?.y = y
    }
}