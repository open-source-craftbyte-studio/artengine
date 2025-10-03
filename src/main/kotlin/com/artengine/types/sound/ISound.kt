package com.artengine.types.sound

import com.artengine.types.sound.impl.SoundManager
import java.util.UUID

interface ISound {
    fun getID(): UUID

    fun getName(): String

    fun getParent(): SoundManager

    fun playOneShot(volume: Float): Unit

    fun play(volume: Float): Unit

    fun playInLoop(volume: Float): Unit

    fun stop(): Unit

    fun isPlaying(): Boolean

    fun setVolume(level: Float): Unit

    fun getVolume(): Float

    fun fadeIn(duration: Long, startVolume: Float, targetVolume: Float, playMethod: (Float) -> Unit): Unit

    fun fadeOut(duration: Long, targetVolume: Float, stopAfter: Boolean): Unit
}