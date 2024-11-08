package com.dev.radziu.lib.managers

import com.dev.radziu.lib.types.GameSound
import java.util.UUID

@Suppress("unused")
class SoundManager {
    private val sounds = mutableListOf<GameSound>()

    fun createSound(name: String, filePath: String): GameSound {
        val sound = GameSound(name, filePath, this)
        sounds.add(sound)

        return sound
    }

    fun getSoundByName(name: String): GameSound? {
        return sounds.find { it.name == name }
    }

    fun removeSoundByName(name: String) {
        sounds.removeIf { it.name == name }
    }

    fun removeSoundById(id: UUID) {
        sounds.removeIf { it.id == id }
    }

    fun stopAllSounds() {
        sounds.forEach { it.stop() }
        sounds.clear()
    }
}