package lib.managers

import lib.types.GameSound

class SoundManager {
    private val sounds = mutableListOf<GameSound>()

    fun createSound(name: String, filePath: String): GameSound {
        val sound = GameSound(name, filePath)
        sounds.add(sound)

        return sound
    }

    fun getSoundByName(name: String): GameSound? {
        return sounds.find { it.name == name }
    }

    fun removeSoundByName(name: String) {
        sounds.removeIf { it.name == name }
    }

    fun stopAllSounds() {
        sounds.forEach { it.stop() }
        sounds.clear()
    }
}