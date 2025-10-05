package com.artengine.types.entity

interface IEntityManager {
    fun earlyUpdate()
    fun update()
    fun lateUpdate()
}