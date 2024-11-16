package com.dev.radziu.types.`object`

import java.awt.Graphics
import java.awt.image.BufferedImage
import javax.imageio.ImageIO

@Suppress("unused")
class Sprite(private val parent: GameObject) {
    var sprite: BufferedImage? = null
    var defaultSprite: BufferedImage? = null
    var zIndex: Int = 0
    var opacity: Float = 1.0f

    fun set(path: String, width: Int, height: Int, zIndex: Int = 0) {
        try {
            sprite = ImageIO.read(javaClass.getResource(path))
            defaultSprite = ImageIO.read(javaClass.getResource(path))
            parent.width = width
            parent.height = height
            this.zIndex = zIndex
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun draw(graphic: Graphics) {
        if (sprite == null) return
        graphic.drawImage(
            sprite,
            parent.x.toInt(),
            parent.y.toInt(),
            parent.width,
            parent.height,
            null,
        )
    }
}