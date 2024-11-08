package com.dev.radziu.lib.types

import com.dev.radziu.lib.managers.SoundManager
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip
import java.util.*
import javax.sound.sampled.FloatControl
import javax.sound.sampled.LineEvent
import javax.sound.sampled.LineListener

@Suppress("unused")
class GameSound(val name: String, filePath: String, val parent: SoundManager) {
    val id: UUID = UUID.randomUUID()
    private var clip: Clip? = null
    private var volumeControl: FloatControl? = null
    var volumeLevel: Float = 0f
        private set

    init {
        try {
            val audioInputStream = AudioSystem.getAudioInputStream(javaClass.getResource(filePath))
            clip = AudioSystem.getClip()
            clip?.open(audioInputStream)
            volumeControl = clip?.getControl(FloatControl.Type.MASTER_GAIN) as? FloatControl
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playOneShot(volume: Float = 0.5f) {
        setVolume(volume)
        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            start()

            val listener = object : LineListener {
                override fun update(event: LineEvent) {
                    if (event.type == LineEvent.Type.STOP) {
                        parent.removeSoundById(id)
                        removeLineListener(this)
                    }
                }
            }

            addLineListener(listener)
        }
    }

    fun play(volume: Float = 0.5f) {
        setVolume(volume)
        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            start()
        }
    }

    fun loop(volume: Float = 0.5f) {
        setVolume(volume)

        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            loop(Clip.LOOP_CONTINUOUSLY)
        }
    }

    fun stop() {
        clip?.stop()
    }

    fun isPlaying(): Boolean {
        return clip?.isRunning ?: false
    }

    fun setVolume(level: Float) {
        volumeControl?.apply {
            val min = minimum
            val max = maximum
            val volume = min + (max - min) * level.coerceIn(0f, 1f)
            value = volume
        }

        volumeLevel = level
    }

    fun fadeIn(duration: Long = 2000, startVolume: Float = 0f, targetVolume: Float = 1f, method: (Float) -> Unit) {
        volumeControl?.apply {
            val steps = (duration / 100).toInt()
            val volumeStep = (targetVolume - startVolume) / steps
            var currentVolume = startVolume

            setVolume(startVolume + (targetVolume - startVolume) * currentVolume)
            if (!clip?.isRunning!!) method(currentVolume)

            Thread {
                repeat(steps) {
                    currentVolume = (currentVolume + volumeStep).coerceIn(0f, targetVolume)
                    val adjustedVolume = startVolume + (targetVolume - startVolume) * currentVolume
                    setVolume(adjustedVolume)
                    Thread.sleep(100)
                }
            }.start()
            setVolume(targetVolume)
        }
    }

    fun fadeOut(duration: Long = 2000, targetVolume: Float = 0f, stopAfter: Boolean = true) {
        volumeControl?.apply {
            val startVolume = volumeLevel
            val steps = (duration / 100).toInt()
            val volumeStep = (startVolume - targetVolume) / steps
            var currentVolume = startVolume

            Thread {
                repeat(steps) {
                    currentVolume = (currentVolume - volumeStep).coerceIn(targetVolume, startVolume)
                    setVolume(currentVolume)
                    Thread.sleep(100)
                }

                setVolume(targetVolume)
                if (stopAfter) clip?.stop()
            }.start()
        }
    }
}