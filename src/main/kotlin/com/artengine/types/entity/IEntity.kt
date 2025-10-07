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
    fun getDimensions(): Pair<Int, Int>
    fun setDimensions(width: Int, height: Int)
    fun getPosition(): Pair<Int, Int>
    fun setPosition(x: Int, y: Int)
    fun setAtCenterOfPoint(xAxis: Int, yAxis: Int)
    fun setAtTopOfPoint(xAxis: Int, yAxis: Int)
    fun setAtBottomOfPoint(xAxis: Int, yAxis: Int)
    fun setAtLeftOfPoint(xAxis: Int, yAxis: Int)
    fun setAtRightOfPoint(xAxis: Int, yAxis: Int)
    fun setAtTopLeftCorner(xAxis: Int, yAxis: Int)
    fun setAtTopRightCorner(xAxis: Int, yAxis: Int)
    fun setAtBottomLeftCorner(xAxis: Int, yAxis: Int)
    fun setAtBottomRightCorner(xAxis: Int, yAxis: Int)
    fun getDistanceTo(entity: Entity, offsetX: Int, offsetY: Int): Int
}