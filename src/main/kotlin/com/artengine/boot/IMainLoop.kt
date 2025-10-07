package com.artengine.boot

interface IMainLoop {
    fun run()
    fun setTargetFPS(targetFps: Int)
    fun getCurrentFPS(): Int
    fun getDeltaTime(): Float
}