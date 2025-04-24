package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.SoundManager

val soundMixer = SoundMixer()

class SoundMixer {
    val soundManager: SoundManager = SoundManager()
    val mainMenuAmbient = soundManager.createSound("loop", "/scenes/sounds/ambient.wav")
    val gameAmbient = soundManager.createSound("loop", "/scenes/sounds/loop.wav")

    var isGameMusicPlaying = false
    var isMainMenuMusicPlaying = false

    var door1 = soundManager.createSound("door_1","/scenes/sounds/door-1.wav")
    var door2 = soundManager.createSound("door_2","/scenes/sounds/door-2.wav")
    var doorSound = false

    fun playMainMenuMusic() {
        Thread {
            mainMenuAmbient.fadeIn(4000, 0.1f, 0.7f) { volume -> mainMenuAmbient.loop(volume) }
        }.start()
        isMainMenuMusicPlaying = true
    }

    fun playGameMusic() {
        Thread {
            gameAmbient.fadeIn(4000, 0.1f, 0.7f) { volume -> gameAmbient.loop(volume) }
        }.start()
        isGameMusicPlaying = true
    }

    fun stopMainMenuMusic() {
        if (isMainMenuMusicPlaying) {
            Thread {
                mainMenuAmbient.fadeOut(1000)
            }.start()
        }
    }

    fun stopGameMusic() {
        if (isGameMusicPlaying) {
            Thread {
                gameAmbient.fadeOut(1000)
            }.start()
        }
    }

    fun playDoorSound() {
        doorSound = !doorSound
        val sound = if (doorSound) door1 else door2
        Thread {
            sound.playOneShot(0.5f)
        }.start()
    }

}