package com.dev.radziu.misc

import com.dev.radziu.game
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.GameObjectType
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

@Suppress("unused")
class IntroScene : GameScene("IntroScene") {
    private val logo = createObject("logo", GameObject::class)
    private val text = createObject("text", GameObject::class)
    var current = 0

    override fun onInit() {
        backgroundColor = Color.BLACK

        val center = mainCamera.getCenterPoint()
        val logoSize = game.window.windowHeight / 3
        val textSize = logoSize / 5

        logo.sprite.set("/chan.png",logoSize,logoSize,1)
        logo.setAtCenterOfPoint(center.first, center.second - (game.window.windowHeight / 20))
        logo.enable()

        text.type = GameObjectType.TEXT
        text.text.set(
            " ArtEngine",
            1500,
            textSize,
            Color.WHITE,
            BasicStroke(12f),
            text.loadFont("/fonts/PS2P.ttf", Font.PLAIN, textSize/2),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            1,
        )
        text.setAtCenterOfPoint(center.first, logo.y + logo.height + (game.window.windowHeight / 20))
        text.enable()

        mainCamera.enable()
        enable()
    }

    override fun update() {
        val opacity = when {
            current <= 2000 -> current / 2000f
            current <= 4000 -> 1f
            else -> 1f - ((current - 4000) / 2000f)
        }.coerceIn(0f, 1f)

        text.text.opacity = opacity
        logo.sprite.opacity = opacity
    }
}