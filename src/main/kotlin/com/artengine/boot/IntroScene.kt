package com.artengine.boot

import com.artengine.Engine
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.impl.Entity
import com.artengine.types.misc.HorizontalAlignment
import com.artengine.types.misc.TextOverflowStyle
import com.artengine.types.misc.VerticalAlignment
import com.artengine.types.scene.impl.Scene
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

@Suppress("unused")
class IntroScene(val engine: Engine) : Scene(engine, "IntroScene") {
    private val logo = entities.createEntity("logo", Entity::class, 0.0, 0.0)
    private val text = entities.createEntity("text", Entity::class, 0.0, 0.0)
    var current = 0

    override fun onInit() {
        setBackgroundColor(Color.BLACK)

        val center = getMainCamera().getCenterPoint()
        val logoSize = engine.window.windowHeight / 3.0
        val textSize = logoSize / 5.0

        logo.getSprite().set("/images/chan.png",logoSize,logoSize,1)
        logo.setAtCenterOfPoint(center.first, center.second - (engine.window.windowHeight / 20))
        logo.enable()

        text.setType(EntityType.TEXT)
        text.getText().set(
            " ArtEngine",
            1500.0,
            textSize,
            Color.WHITE,
            BasicStroke(12f),
            engine.utils.loadFont("/fonts/PS2P.ttf", Font.PLAIN, textSize/2),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            1,
        )
        text.setAtCenterOfPoint(
            center.first,
            logo.getPosition().second + logo.getDimensions().second + (engine.window.windowHeight / 20)
        )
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

        text.getText().opacity = opacity
        logo.getSprite().opacity = opacity
    }
}