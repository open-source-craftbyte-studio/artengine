package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.i18n.eng
import main.kotlin.com.dev.radziu.i18n.pl as pl
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.DialogManager
import main.kotlin.com.dev.radziu.services.GameManager
import main.kotlin.com.dev.radziu.services.LearningManager
import main.kotlin.com.dev.radziu.services.MissionManager
import main.kotlin.com.dev.radziu.services.PlayerEquipment
import main.kotlin.com.dev.radziu.services.PlayerStats
import main.kotlin.com.dev.radziu.services.SaveManager
import main.kotlin.com.dev.radziu.services.TimeManager
import main.kotlin.com.dev.radziu.services.dialogManager
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import main.kotlin.com.dev.radziu.utils.config
import java.awt.Color
import java.awt.Cursor

const val MAIN_MENU_SCENE = "main_menu_scene"

@Suppress("unused")
class MainMenu : GameScene(MAIN_MENU_SCENE) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/ambient.wav")
    private var isSaveMenuOn = false
    private var isSettingsMenuOn = false

    private val play = createObject("play", MainMenuButton::class)
    private val settings = createObject("settings", MainMenuButton::class)
    private val loadButton = createObject("load", MainMenuButton::class)
    private val exit = createObject("exit", MainMenuButton::class)

    private val save1 = createObject("save1", MainMenuButton::class)
    private val save2 = createObject("save2", MainMenuButton::class)
    private val save3 = createObject("save3", MainMenuButton::class)
    private val returnButton = createObject("exitSave", MainMenuButton::class)

    private val lang = createObject("lang", MainMenuButton::class)

    private val space = 20
    private val height = 100
    private val width = 600
    private var yOffset = mainCamera.getBottomPosition() - 40
    private val xOffset = mainCamera.getLeftPosition() + 40

    override fun onInit() {
        backgroundColor = Color.BLACK
        backgroundImage = "/scenes/backgrounds/mainMenu.png"
        mainCamera.enable()
        enable()

        yOffset -= height + space
        exit.setAtTopRightCorner(xOffset, yOffset)
        exit.setData("ui.exit", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
                game.exit()
            }
        }

        returnButton.setAtTopRightCorner(xOffset, yOffset)
        returnButton.setData("ui.return", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
                if (isSaveMenuOn) {
                    changeSaveContextStatus()
                }

                if (isSettingsMenuOn) {
                    changeSettingsContextStatus()
                }
            }
        }

        yOffset -= height + space
        returnButton.disable()

        settings.setAtTopRightCorner(xOffset, yOffset)
        settings.setData("ui.settings", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) changeSettingsContextStatus()
        }
        save3.setAtTopRightCorner(xOffset, yOffset)
        save3.setData("ui.save_3", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) readSave("save3")
        }

        lang.setAtTopRightCorner(xOffset, yOffset)
        lang.setData("ui.lang", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) {
                if (i18n.currentLanguage == eng) {
                    i18n.changeLanguage(pl)
                } else {
                    i18n.changeLanguage(eng)
                }
            }
        }


        yOffset -= height + space
        save3.disable()
        lang.disable()

        loadButton.setAtTopRightCorner(xOffset, yOffset)
        loadButton.setData("ui.load", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) changeSaveContextStatus()
        }
        save2.setAtTopRightCorner(xOffset, yOffset)
        save2.setData("ui.save_2", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) readSave("save2")
        }
        yOffset -= height + space
        save2.disable()

        play.setAtTopRightCorner(xOffset, yOffset)
        play.setData("ui.start", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) startNewGame()
        }
        save1.setAtTopRightCorner(xOffset, yOffset)
        save1.setData("ui.save_1", height, width) {
            if (inputManager.onMousePress(input.mouseAction)) readSave("save1")
        }
        save1.disable()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun changeSettingsContextStatus() {
        isSettingsMenuOn = !isSettingsMenuOn

        if (isSettingsMenuOn) {
            play.disable()
            loadButton.disable()
            settings.disable()
            exit.disable()

            lang.enable()
            returnButton.enable()
        } else {
            play.enable()
            loadButton.enable()
            settings.enable()
            exit.enable()

            lang.disable()
            returnButton.disable()
        }
    }

    fun changeSaveContextStatus() {
        isSaveMenuOn = !isSaveMenuOn

        if (isSaveMenuOn) {
            play.disable()
            loadButton.disable()
            settings.disable()
            exit.disable()

            save1.enable()
            save2.enable()
            save3.enable()
            returnButton.enable()
        } else {
            play.enable()
            loadButton.enable()
            settings.enable()
            exit.enable()

            save1.disable()
            save2.disable()
            save3.disable()
            returnButton.disable()
        }
    }

    fun readSave(saveName: String) {
        try {
            val scenes = sceneManager.gameScenes.toList()
            scenes.forEach { scene ->
                if (name != scene.name) {
                    scene.disable()
                    scene.gameObjects.forEach { gameObject ->
                        gameObject.disable()
                    }
                    sceneManager.reloadScene(scene.id)
                }
            }

            gameManager = GameManager()
            dialogManager = DialogManager()
            missionManager = MissionManager()
            playerEquipment = PlayerEquipment()
            playerStats = PlayerStats()
            saveManager = SaveManager()
            timeManager = TimeManager()
            learningManager = LearningManager()
            timeManager.startTimeLoop()

            saveManager.loadGame(saveName)
            val scene = sceneManager.getSceneByName(gameManager.currentScene) ?: return
            scene.enable()
            scene.mainCamera.enable()

            mainCamera.disable()
            disable()
            changeSaveContextStatus()
            gameCanvas.setNewCursor(Cursor.getDefaultCursor())
        } catch(err: Exception) {
            startNewGame()
            changeSaveContextStatus()
        }
    }

    fun startNewGame() {
        val scenes = sceneManager.gameScenes.toList()
        scenes.forEach { scene ->
            if (name != scene.name) {
                scene.disable()
                scene.gameObjects.forEach { gameObject ->
                    gameObject.disable()
                }
                sceneManager.reloadScene(scene.id)
            }
        }

        gameManager = GameManager()
        dialogManager = DialogManager()
        missionManager = MissionManager()
        playerEquipment = PlayerEquipment()
        playerStats = PlayerStats()
        saveManager = SaveManager()
        timeManager = TimeManager()
        learningManager = LearningManager()

        timeManager.hour = config.initHour
        timeManager.minute = config.initMinute
        timeManager.month = config.initMonth
        timeManager.year = config.initYear
        timeManager.startTimeLoop()

        val scene = sceneManager.getSceneByName(gameManager.currentScene) ?: return
        scene.enable()
        scene.mainCamera.enable()

        mainCamera.disable()
        disable()
        gameCanvas.setNewCursor(Cursor.getDefaultCursor())
    }

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}