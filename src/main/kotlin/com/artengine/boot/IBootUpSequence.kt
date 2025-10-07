package com.artengine.boot

interface IBootUpSequence {
    fun init()
    fun run (onComplete: () -> Unit)
}