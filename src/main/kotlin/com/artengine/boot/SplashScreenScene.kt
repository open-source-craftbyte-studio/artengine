package com.artengine.boot

import com.artengine.Engine
import com.artengine.shared.ItemConfig
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.impl.Entity
import com.artengine.types.misc.HorizontalAlignment
import com.artengine.types.misc.TextOverflowStyle
import com.artengine.types.misc.VerticalAlignment
import com.artengine.types.scene.impl.Scene
import com.artengine.types.sound.impl.Sound
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Font

@Suppress("unused")
class SplashScreenScene(val engine: Engine) : Scene("SplashScreenScene", engine) {
    private val logo = entities.createItem<Entity>(ItemConfig.EntityConfig("logo", Entity::class, 0.0, 0.0))
    private val text = entities.createItem<Entity>(ItemConfig.EntityConfig("text", Entity::class, 0.0, 0.0))
    val introSound = engine.soundManager.createItem<Sound>(ItemConfig.SoundConfig("Intro","/sounds/intro.wav"))

    var current = 0

    override fun getIndexPriority(): Int = 0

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

    fun playMusic() {
        introSound.playOneShot(1f)
    }
}