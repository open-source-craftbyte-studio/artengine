package com.artengine.scenes

import com.artengine.Engine
import com.artengine.config.config
import com.artengine.shared.CreateItemConfig
import com.artengine.types.entity.EntityType
import com.artengine.types.entity.impl.Entity
import com.artengine.types.misc.HorizontalAlignment
import com.artengine.types.misc.TextOverflowStyle
import com.artengine.types.misc.VerticalAlignment
import com.artengine.types.scene.impl.Scene
import com.artengine.types.sound.impl.Sound
import java.awt.BasicStroke
import java.awt.Color

@Suppress("unused")
class SplashScreenScene(val engine: Engine) : Scene(config.boot.sceneName, engine) {
    private val introSound = engine.soundManager.createItem<Sound>(
        CreateItemConfig.Sound("intro", config.boot.introSoundPath)
    )
    private val logo = entities.createItem<Entity>(
        CreateItemConfig.Entity("logo", Entity::class, 0, 0)
    )
    private val text = entities.createItem<Entity>(
        CreateItemConfig.Entity("text", Entity::class, 0, 0)
    )

    private var currentFrame = 0

    override fun onInit() {
        setBackgroundColor(Color.BLACK)

        val center = getMainCamera().getCenterPoint()
        val chanHeight = engine.window.getDimensions().second / config.boot.chanHeightRatio
        val engineNameHeight = chanHeight / config.boot.nameHeightRatio

        logo.getSprite().set(config.chanPath,chanHeight,chanHeight,1)
        logo.setAtCenterOfPoint(center.first, center.second - (engine.window.getDimensions().second / 20))
        logo.enable()

        text.setType(EntityType.TEXT)
        text.getText().set(
            config.engineName,
            config.boot.nameWidth,
            engineNameHeight,
            Color.WHITE,
            BasicStroke(12f),
            engine.utils.loadFont(config.fontPath, config.fontStyle, engineNameHeight/2),
            TextOverflowStyle.TRUNCATE,
            HorizontalAlignment.CENTER,
            VerticalAlignment.MIDDLE,
            1,
        )
        text.setAtCenterOfPoint(
            center.first,
            logo.getPosition().second + logo.getDimensions().second + (engine.window.getDimensions().second / 20)
        )
        text.enable()

        getMainCamera().enable()
        enable()
    }

    override fun update() {
        val stepOne = config.boot.introLength / 3f
        val stepTwo = stepOne * 2

        val opacity = when {
            currentFrame <= stepOne -> currentFrame / stepOne
            currentFrame <= stepTwo -> 1f
            else -> 1f - (currentFrame - stepTwo) / stepOne
        }.coerceIn(0f, 1f)

        text.getText().opacity = opacity
        logo.getSprite().opacity = opacity
    }

    fun getCurrentFrame() = currentFrame

    fun setCurrentFrame(newCurrentFrame: Int) {
        currentFrame = newCurrentFrame
    }

    fun playMusic() {
        introSound.playOneShot(config.boot.introSoundVolume)
    }
}