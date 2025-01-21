package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import main.kotlin.com.dev.radziu.services.saveManager
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

class TextHUD(name: String, scene: GameScene) : GameObject(name, scene) {
    init {
        type = GameObjectType.TEXT
    }

    fun set(textValue: String, textAlignment: HorizontalAlignment, width: Int = 200, fontSize: Int = 24) {
        text.set(
            textValue,
            width,
            fontSize,
            Color.WHITE,
            BasicStroke(12f),
            loadFont("/fonts/PS2P.ttf", Font.PLAIN, fontSize/2),
            TextOverflowStyle.TRUNCATE,
            textAlignment,
            VerticalAlignment.TOP,
            405,
        )
    }

    fun textUpdate(textValue: String) {
        text.text = textValue
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}