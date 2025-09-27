package com.artengine.misc

import com.artengine.game
import com.artengine.types.entity.Entity
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.HorizontalAlignment
import com.artengine.types.entity.TextOverflowStyle
import com.artengine.types.entity.VerticalAlignment
import com.artengine.types.scene.impl.Scene
import com.artengine.utils
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

@Suppress("unused")
class IntroScene : Scene("IntroScene") {
    private val logo = entities.createEntity("logo", Entity::class, 0.0, 0.0)
    private val text = entities.createEntity("text", Entity::class, 0.0, 0.0)
    var current = 0

    override fun onInit() {
        setBackgroundColor(Color.BLACK)

        val center = getMainCamera().getCenterPoint()
        val logoSize = game.window.windowHeight / 3
        val textSize = logoSize / 5

        logo.sprite.set("/images/chan.png",logoSize,logoSize,1)
        logo.setAtCenterOfPoint(center.first, center.second - (game.window.windowHeight / 20))
        logo.enable()

        text.type = EntityType.TEXT
        text.text.set(
            " ArtEngine",
            1500,
            textSize,
            Color.WHITE,
            BasicStroke(12f),
            utils.loadFont("/fonts/PS2P.ttf", Font.PLAIN, textSize/2),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            1,
        )
        text.setAtCenterOfPoint(center.first, logo.y + logo.height + (game.window.windowHeight / 20))
        text.enable()

        getMainCamera().enable()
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