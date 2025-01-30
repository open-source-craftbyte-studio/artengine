package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.services.DialogManager
import main.kotlin.com.dev.radziu.services.GameManager
import main.kotlin.com.dev.radziu.services.MissionManager
import main.kotlin.com.dev.radziu.services.PlayerEquipment
import main.kotlin.com.dev.radziu.services.PlayerStats
import main.kotlin.com.dev.radziu.services.SaveManager
import main.kotlin.com.dev.radziu.services.TimeManager
import main.kotlin.com.dev.radziu.services.dialogManager
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.missionManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import java.awt.Color
import java.awt.Cursor

const val MAIN_MENU_SCENE = "main_menu_scene"

@Suppress("unused")
class MainMenu : GameScene(MAIN_MENU_SCENE) {
    private val musicLoop = soundManger.createSound("loop", "/scenes/sounds/ambient.wav")
    private var isSaveMenuOn = false

    private val play = createObject("play", MainMenuButton::class)
    private val settings = createObject("settings", MainMenuButton::class)
    private val loadButton = createObject("load", MainMenuButton::class)
    private val exit = createObject("exit", MainMenuButton::class)

    private val save1 = createObject("save1", MainMenuButton::class)
    private val save2 = createObject("save2", MainMenuButton::class)
    private val save3 = createObject("save3", MainMenuButton::class)
    private val exitSave = createObject("exitSave", MainMenuButton::class)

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
        exit.setData("Exit", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
                game.exit()
            }
        }

        exitSave.setAtTopRightCorner(xOffset, yOffset)
        exitSave.setData("Return", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
                changeSettingsMenu()
            }
        }

        yOffset -= height + space
        exitSave.disable()

        settings.setAtTopRightCorner(xOffset, yOffset)
        settings.setData("Settings", height, width) {}
        save3.setAtTopRightCorner(xOffset, yOffset)
        save3.setData("Save 3", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) readSave("save3")
        }
        yOffset -= height + space
        save3.disable()

        loadButton.setAtTopRightCorner(xOffset, yOffset)
        loadButton.setData("Load", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) changeSettingsMenu()
        }
        save2.setAtTopRightCorner(xOffset, yOffset)
        save2.setData("Save 2", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) readSave("save2")
        }
        yOffset -= height + space
        save2.disable()

        play.setAtTopRightCorner(xOffset, yOffset)
        play.setData("Start", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) startNewGame()
        }
        save1.setAtTopRightCorner(xOffset, yOffset)
        save1.setData("Save 1", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) readSave("save1")
        }
        save1.disable()
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun changeSettingsMenu() {
        isSaveMenuOn = !isSaveMenuOn

        if (isSaveMenuOn) {
            play.disable()
            loadButton.disable()
            settings.disable()
            exit.disable()

            save1.enable()
            save2.enable()
            save3.enable()
            exitSave.enable()
        } else {
            play.enable()
            loadButton.enable()
            settings.enable()
            exit.enable()

            save1.disable()
            save2.disable()
            save3.disable()
            exitSave.disable()
        }
    }

    fun readSave(saveName: String) {
        try {
            val scenes = sceneManager.gameScenes.toList()
            scenes.forEach { scene -> if (name != scene.name) sceneManager.reloadScene(scene.id) }

            gameManager = GameManager()
            dialogManager = DialogManager()
            missionManager = MissionManager()
            playerEquipment = PlayerEquipment()
            playerStats = PlayerStats()
            saveManager = SaveManager()
            timeManager = TimeManager()
            timeManager.startTimeLoop()

            saveManager.loadGame(saveName)
            val scene = sceneManager.getSceneByName(gameManager.currentScene) ?: return
            scene.enable()
            scene.mainCamera.enable()

            mainCamera.disable()
            disable()
            changeSettingsMenu()
            gameCanvas.setNewCursor(Cursor.getDefaultCursor())
        } catch(err: Exception) {
            startNewGame()
            changeSettingsMenu()
        }
    }

    fun startNewGame() {
        val scenes = sceneManager.gameScenes.toList()
        scenes.forEach { scene -> if (name != scene.name) sceneManager.reloadScene(scene.id) }

        gameManager = GameManager()
        dialogManager = DialogManager()
        missionManager = MissionManager()
        playerEquipment = PlayerEquipment()
        playerStats = PlayerStats()
        saveManager = SaveManager()
        timeManager = TimeManager()

        timeManager.hour = 6
        timeManager.year = 2024
        timeManager.month = 7
        timeManager.startTimeLoop()

        val scene = sceneManager.getSceneByName(gameManager.currentScene) ?: return
        scene.enable()
        scene.mainCamera.enable()

        mainCamera.disable()
        disable()
        gameCanvas.setNewCursor(Cursor.getDefaultCursor())
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "scene.${name}.test", "test")
    }

    fun load(fileName: String) {}
}