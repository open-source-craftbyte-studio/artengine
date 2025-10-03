package com.artengine.types.sound.impl

import com.artengine.types.sound.ISoundManager
import java.util.UUID

@Suppress("unused")
class SoundManager: ISoundManager {
    private val sounds = mutableListOf<Sound>()

    override fun createSound(name: String, filePath: String): Sound {
        val sound = Sound(name, filePath, this)
        sounds.add(sound)

        return sound
    }

    override fun getSoundByName(name: String): Sound? {
        return sounds.find { it.getName() == name }
    }

    override fun removeSoundByName(name: String) {
        sounds.removeIf { it.getName() == name }
    }

    override fun removeSoundById(id: UUID) {
        sounds.removeIf { it.getID() == id }
    }

    override fun stopAllSounds() {
        sounds.forEach { it.stop() }
        sounds.clear()
    }
}