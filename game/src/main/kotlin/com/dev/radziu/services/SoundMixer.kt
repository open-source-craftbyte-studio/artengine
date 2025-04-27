package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.SoundManager

val soundMixer = SoundMixer()

class SoundMixer {
    val soundManager: SoundManager = SoundManager()
    val mainMenuAmbient = soundManager.createSound("loop", "/scenes/sounds/ambient.wav")
    val gameAmbient = soundManager.createSound("loop", "/scenes/sounds/loop.wav")

    var isGameMusicPlaying = false
    var isMainMenuMusicPlaying = false

    val door1 = soundManager.createSound("door_1","/scenes/sounds/door-1.wav")
    val door2 = soundManager.createSound("door_2","/scenes/sounds/door-2.wav")
    var doorSound = false

    val workSound = soundManager.createSound("workSound","/scenes/sounds/bep.wav")
    val paySound = soundManager.createSound("paySound","/scenes/sounds/cash.wav")
    val sleepSound = soundManager.createSound("sleepSound","/scenes/sounds/snore.wav")
    val learnSound = soundManager.createSound("learnSound","/scenes/sounds/page.wav")
    val examSound = soundManager.createSound("examSound","/scenes/sounds/write.wav")
    val lvlUpSound = soundManager.createSound("lvlUpSound","/scenes/sounds/lvl.wav")
    val messageSound = soundManager.createSound("messageSound","/scenes/sounds/message.wav")

    val drinkSound = soundManager.createSound("messageSound","/scenes/sounds/soda.wav")
    val newMissionSound = soundManager.createSound("messageSound","/scenes/sounds/start.wav")
    val doneMissionSound = soundManager.createSound("messageSound","/scenes/sounds/done.wav")
    val pcSound = soundManager.createSound("messageSound","/scenes/sounds/type.wav")
    val pickSound = soundManager.createSound("messageSound","/scenes/sounds/pickup.wav")
    val buttonHoverSound = soundManager.createSound("messageSound","/scenes/sounds/button_s.wav")
    val buttonClickSound = soundManager.createSound("messageSound","/scenes/sounds/button_c.wav")


    fun playMainMenuMusic() {
        Thread {
            mainMenuAmbient.fadeIn(4000, 0.1f, 0.7f) { volume -> mainMenuAmbient.loop(volume) }
        }.start()
        isMainMenuMusicPlaying = true
    }

    fun playGameMusic() {
        Thread {
            gameAmbient.fadeIn(2000, 0.1f, 0.6f) { volume -> gameAmbient.loop(volume) }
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

    fun playWorkSound() {
        Thread {
            workSound.playOneShot(0.5f)
            Thread.sleep(1000)
            workSound.playOneShot(0.5f)
            Thread.sleep(1000)
            workSound.playOneShot(0.5f)
        }.start()
    }

    fun playPaySound() {
        Thread {
            paySound.playOneShot(0.5f)
        }.start()
    }

    fun playSleepSound() {
        Thread {
            sleepSound.playOneShot(0.5f)
            Thread.sleep(1500)
            sleepSound.playOneShot(0.5f)
        }.start()
    }

    fun playLearnSound() {
        Thread {
            learnSound.playOneShot(0.7f)
            Thread.sleep(2000)
            learnSound.playOneShot(0.7f)
        }.start()
    }

    fun playExamSound() {
        Thread {
            examSound.playOneShot(0.5f)
        }.start()
    }

    fun playLvlUpSound() {
        Thread {
            lvlUpSound.playOneShot(0.5f)
        }.start()
    }

    fun playMessageSound() {
        Thread {
            messageSound.playOneShot(0.5f)
        }.start()
    }

    fun playDrinkSound() {
        Thread {
            drinkSound.playOneShot(0.8f)
        }.start()
    }

    fun playDoneMissionSound() {
        Thread {
            doneMissionSound.playOneShot(0.5f)
        }.start()
    }

    fun playPcSound() {
        Thread {
            pcSound.playOneShot(0.8f)
        }.start()
    }

    fun playPickSound() {
        Thread {
            pickSound.playOneShot(0.5f)
        }.start()
    }

    fun playButtonHoverSound() {
        Thread {
            buttonHoverSound.playOneShot(0.5f)
        }.start()
    }

    fun playButtonClickSound() {
        Thread {
            buttonClickSound.playOneShot(0.5f)
        }.start()
    }

    fun playNoteSound() {
        Thread {
            learnSound.playOneShot(0.6f)
        }.start()
    }
}