package com.artengine.types.sound.impl

import com.artengine.shared.Object
import com.artengine.types.scene.impl.Scene
import com.artengine.types.sound.ISound
import java.util.UUID
import javax.sound.sampled.AudioSystem
import javax.sound.sampled.Clip
import javax.sound.sampled.FloatControl
import javax.sound.sampled.LineEvent
import javax.sound.sampled.LineListener

@Suppress("unused")
class Sound(
    private val name: String,
    filePath: String,
    val soundManager: SoundManager
): Object, ISound {
    private val id: UUID = UUID.randomUUID()
    private var clip: Clip? = null
    private var volumeControl: FloatControl? = null
    private var volumeLevel: Float = 0f
    private var isEnabled: Boolean = true
    private var zIndex: Int = 0

    init {
        try {
            val resourceUrl = javaClass.classLoader.getResource(filePath)
                ?: Thread.currentThread().contextClassLoader.getResource(filePath)
                ?: javaClass.getResource(filePath)

            println("Loading $filePath")
            val audioInputStream = AudioSystem.getAudioInputStream(resourceUrl)


            clip = AudioSystem.getClip()
            clip?.open(audioInputStream)
            volumeControl = clip?.getControl(FloatControl.Type.MASTER_GAIN) as? FloatControl
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getID(): UUID = id

    override fun getName(): String = name

    override fun getIndexPriority(): Int = zIndex

    override fun getParent(): SoundManager = soundManager

    override fun disable() {
        stop()
        isEnabled = false
    }

    override fun enable() {
        isEnabled = true
    }

    override fun isEnabled(): Boolean = isEnabled

    override fun getScene(): Scene? {
        return null
    }

    override fun playOneShot(volume: Float) {
        if (!isEnabled) return
        setVolume(volume)
        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            start()

            val listener = object : LineListener {
                override fun update(event: LineEvent) {
                    if (event.type == LineEvent.Type.STOP) {
                        soundManager.getItemByID(id)?.let { item -> soundManager.removeItem(item) }
                        removeLineListener(this)
                    }
                }
            }

            addLineListener(listener)
        }
    }

    override fun play(volume: Float) {
        if (!isEnabled) return
        setVolume(volume)
        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            start()
        }
    }

    override fun playInLoop(volume: Float) {
        if (!isEnabled) return
        setVolume(volume)

        clip?.apply {
            if (isRunning) stop()
            framePosition = 0
            loop(Clip.LOOP_CONTINUOUSLY)
        }
    }

    override fun stop() {
        clip?.stop()
    }

    override fun isPlaying(): Boolean {
        return clip?.isRunning ?: false
    }

    override fun setVolume(level: Float) {
        if (!isEnabled) return
        volumeControl?.apply { value = minimum + (maximum - minimum) * level.coerceIn(0f, 1f) }
        volumeLevel = level
    }

    override fun getVolume(): Float = volumeLevel

    override fun fadeIn(duration: Long, startVolume: Float, targetVolume: Float, playMethod: (Float) -> Unit) {
        if (!isEnabled) return
        volumeControl?.apply {
            val steps = (duration / 100).toInt()
            val volumeStep = (targetVolume - startVolume) / steps
            var currentVolume = startVolume

            setVolume(startVolume + (targetVolume - startVolume) * currentVolume)
            if (!clip?.isRunning!!) playMethod(currentVolume)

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

    override fun fadeOut(duration: Long, targetVolume: Float, stopAfter: Boolean) {
        if (!isEnabled) return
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