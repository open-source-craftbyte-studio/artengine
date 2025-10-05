package com.artengine.types.entity

import com.artengine.types.entity.impl.Entity
import com.artengine.types.entity.impl.EntityAnimationManager
import com.artengine.types.entity.impl.EntityPhysics
import com.artengine.types.entity.impl.EntitySprite
import com.artengine.types.entity.impl.Text

interface IEntity {
    fun getType(): EntityType
    fun setType(type: EntityType): Unit
    fun getSprite(): EntitySprite
    fun getText(): Text
    fun getAnimationManager(): EntityAnimationManager
    fun getPhysics(): EntityPhysics
    fun destroy(): Unit
    fun updateMouse(): Unit
    fun getDimensions(): Pair<Double, Double>
    fun setDimensions(width: Double, height: Double): Unit
    fun getPosition(): Pair<Double, Double>
    fun setPosition(x: Double, y: Double): Unit
    fun setAtCenterOfPoint(xAxis: Double, yAxis: Double): Unit
    fun setAtTopOfPoint(xAxis: Double, yAxis: Double): Unit
    fun setAtBottomOfPoint(xAxis: Double, yAxis: Double): Unit
    fun setAtLeftOfPoint(xAxis: Double, yAxis: Double): Unit
    fun setAtRightOfPoint(xAxis: Double, yAxis: Double): Unit
    fun setAtTopLeftCorner(xAxis: Double, yAxis: Double): Unit
    fun setAtTopRightCorner(xAxis: Double, yAxis: Double): Unit
    fun setAtBottomLeftCorner(xAxis: Double, yAxis: Double): Unit
    fun setAtBottomRightCorner(xAxis: Double, yAxis: Double): Unit
    fun getDistanceTo(entity: Entity, offsetX: Double, offsetY: Double): Double
}