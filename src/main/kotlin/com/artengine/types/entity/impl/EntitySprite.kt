package com.artengine.types.entity.impl

import com.artengine.types.entity.IEntitySprite
import java.awt.Color
import java.awt.Graphics
import java.awt.image.BufferedImage
import javax.imageio.ImageIO
import kotlin.math.max
import kotlin.math.min

@Suppress("unused")
class EntitySprite(private val parent: Entity): IEntitySprite {
    var sprite: BufferedImage? = null
    var defaultSprite: BufferedImage? = null
    var zIndex: Int = 0
    var opacity: Float = 1.0f
    var clipOverflow: Boolean = false
    var clipLog: Boolean = false
    var clipLeft: Int = 0
    var clipRight: Int = 0
    var clipTop: Int = 0
    var clipBottom: Int = 0

    fun set(path: String, width: Double, height: Double, zIndex: Int = 0) {
        try {
            sprite = ImageIO.read(javaClass.getResource(path))
            defaultSprite = ImageIO.read(javaClass.getResource(path))
            parent.setDimensions(width, height)
            this.zIndex = zIndex
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun draw(graphic: Graphics) {
        if (sprite == null) return
        if (clipOverflow) {
            val center = parent.getScene().getMainCamera().getCenterPoint()
            val centerX = center.first
            val centerY = center.second

            val clipX1 = (centerX - clipLeft).toInt()
            val clipY1 = (centerY - clipTop).toInt()
            val clipX2 = (centerX + clipRight).toInt()
            val clipY2 = (centerY + clipBottom).toInt()

            if (clipLog) {
                graphic.color = Color.RED
                graphic.drawRect(clipX1, clipY1, clipX2 - clipX1, clipY2 - clipY1)
            }

            val spriteX1 = parent.getPosition().first.toInt()
            val spriteY1 = parent.getPosition().second.toInt()
            val spriteX2 = parent.getPosition().first.toInt() + parent.getDimensions().first
            val spriteY2 = parent.getPosition().second.toInt() + parent.getDimensions().second

            val visibleX1 = max(clipX1, spriteX1)
            val visibleY1 = max(clipY1, spriteY1)
            val visibleX2 = min(clipX2, spriteX2.toInt())
            val visibleY2 = min(clipY2, spriteY2.toInt())

            if (visibleX1 < visibleX2 && visibleY1 < visibleY2) {
                val spriteWidth = sprite!!.getWidth(null)
                val spriteHeight = sprite!!.getHeight(null)
                val sourceX1 = ((visibleX1 - spriteX1) * spriteWidth.toDouble() / parent.getDimensions().first).toInt()
                val sourceY1 = ((visibleY1 - spriteY1) * spriteHeight.toDouble() / parent.getDimensions().second).toInt()
                val sourceX2 = ((visibleX2 - spriteX1) * spriteWidth.toDouble() / parent.getDimensions().first).toInt()
                val sourceY2 = ((visibleY2 - spriteY1) * spriteHeight.toDouble() / parent.getDimensions().second).toInt()

                graphic.drawImage(
                    sprite,
                    visibleX1, visibleY1, visibleX2, visibleY2,
                    sourceX1, sourceY1, sourceX2, sourceY2,
                    null
                )
            }
        } else {
            graphic.drawImage(
                sprite,
                parent.getPosition().first.toInt(),
                parent.getPosition().second.toInt(),
                parent.getDimensions().first.toInt(),
                parent.getDimensions().second.toInt(),
                null
            )
        }
    }
}