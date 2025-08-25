package main.kotlin.com.dev.radziu.ui.hud

import com.artengine.types.GameScene
import com.artengine.types.`object`.GameObject
import com.artengine.types.`object`.GameObjectType
import com.artengine.types.`object`.HorizontalAlignment
import com.artengine.types.`object`.TextOverflowStyle
import com.artengine.types.`object`.VerticalAlignment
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
}