package com.artengine.types.sound

import com.artengine.types.sound.impl.Sound
import java.util.UUID

interface ISoundManager {
    fun createSound(name: String, filePath: String): Sound
    fun getSoundByName(name: String): Sound?
    fun removeSoundByName(name: String): Unit
    fun removeSoundById(id: UUID): Unit
    fun stopAllSounds(): Unit
}