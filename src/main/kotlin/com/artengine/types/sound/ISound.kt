package com.artengine.types.sound

import com.artengine.types.sound.impl.SoundManager

interface ISound {
    fun getParent(): SoundManager

    fun playOneShot(volume: Float)

    fun play(volume: Float)

    fun playInLoop(volume: Float)

    fun stop()

    fun isPlaying(): Boolean

    fun setVolume(level: Float)

    fun getVolume(): Float

    fun fadeIn(duration: Long, startVolume: Float, targetVolume: Float, playMethod: (Float) -> Unit)

    fun fadeOut(duration: Long, targetVolume: Float, stopAfter: Boolean)
}