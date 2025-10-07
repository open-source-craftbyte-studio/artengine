package com.artengine.types.entity

import com.artengine.types.entity.impl.Entity
import com.artengine.types.entity.impl.EntityAnimationManager
import com.artengine.types.entity.impl.EntityPhysics
import com.artengine.types.entity.impl.EntitySprite
import com.artengine.types.entity.impl.Text

interface IEntity {
    fun getType(): EntityType
    fun setType(type: EntityType)
    fun getSprite(): EntitySprite
    fun getText(): Text
    fun getAnimationManager(): EntityAnimationManager
    fun getPhysics(): EntityPhysics
    fun destroy()
    fun updateMouse()
    fun getDimensions(): Pair<Double, Double>
    fun setDimensions(width: Double, height: Double)
    fun getPosition(): Pair<Double, Double>
    fun setPosition(x: Double, y: Double)
    fun setAtCenterOfPoint(xAxis: Double, yAxis: Double)
    fun setAtTopOfPoint(xAxis: Double, yAxis: Double)
    fun setAtBottomOfPoint(xAxis: Double, yAxis: Double)
    fun setAtLeftOfPoint(xAxis: Double, yAxis: Double)
    fun setAtRightOfPoint(xAxis: Double, yAxis: Double)
    fun setAtTopLeftCorner(xAxis: Double, yAxis: Double)
    fun setAtTopRightCorner(xAxis: Double, yAxis: Double)
    fun setAtBottomLeftCorner(xAxis: Double, yAxis: Double)
    fun setAtBottomRightCorner(xAxis: Double, yAxis: Double)
    fun getDistanceTo(entity: Entity, offsetX: Double, offsetY: Double): Double
}