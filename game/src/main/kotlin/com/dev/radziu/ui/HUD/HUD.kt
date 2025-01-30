package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton

class HUD(name: String, scene: GameScene) : GameObject(name, scene) {
    var player: Player? = null
    var clock = assignedGameScene.createObject("clockHUD", Clock::class)
    var resource = assignedGameScene.createObject("resourceHUD", Resource::class)
    var skillTree = assignedGameScene.createObject("skillTree", SkillTree::class)
    var missionTracker = assignedGameScene.createObject("missionTracker", MissionTracker::class)

    var isMenuOpen = false
    val saveButton1 = assignedGameScene.createObject("saveMock", MainMenuButton::class)
    val saveButton2 = assignedGameScene.createObject("saveMock", MainMenuButton::class)
    val saveButton3 = assignedGameScene.createObject("saveMock", MainMenuButton::class)
    val exitButton = assignedGameScene.createObject("saveMock", MainMenuButton::class)

    private val buttonHeight = 100
    private val buttonWidth = 600

    init {
        saveButton1.disable()
        saveButton1.setData("Save 1", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                saveManager.saveGame("save1")
                changeMenuDisplay()
            }
        }
        saveButton2.disable()
        saveButton2.setData("Save 2", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                saveManager.saveGame("save2")
                changeMenuDisplay()
            }
        }
        saveButton3.disable()
        saveButton3.setData("Save 3", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                saveManager.saveGame("save3")
                changeMenuDisplay()
            }
        }
        exitButton.disable()
        exitButton.setData("Exit", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                changeMenuDisplay()
                exit()
            }
        }
    }

    override fun onEnable() {
        timeManager.startTimeLoop()
        skillTree.disable()
        missionTracker.disable()
    }

    override fun onDisable() {
        timeManager.stopTimeLoop()
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if ((!isAnyMenuOpen() || skillTree.isEnabled()) && inputManager.onPress(KEY._O) && assignedGameScene.name != MAIN_MENU_SCENE) {
            if (skillTree.isEnabled()) {
                skillTree.disable()
                player!!.freezeLoop = false
            } else {
                closeAll()
                player!!.freezeLoop = true
                skillTree.enable()
            }
        }

        if ((!isAnyMenuOpen() || missionTracker.isEnabled()) && inputManager.onPress(KEY._J) && assignedGameScene.name != MAIN_MENU_SCENE) {
            if (missionTracker.isEnabled()) {
                missionTracker.disable()
                player!!.freezeLoop = false
            } else {
                closeAll()
                player!!.freezeLoop = true
                missionTracker.enable()
            }
        }

        if (inputManager.onPress(KEY._ESCAPE) && assignedGameScene.name != MAIN_MENU_SCENE) {
            if (isAnyMenuOpen()) {
                player!!.freezeLoop = false
                closeAll()
            } else {
                changeMenuDisplay()
            }
        }
    }

    fun isAnyMenuOpen(): Boolean {
        return isMenuOpen || missionTracker.isEnabled() || skillTree.isEnabled()
    }

    fun closeAll() {
        if (isMenuOpen) changeMenuDisplay()
        missionTracker.disable()
        skillTree.disable()
    }

    fun exit() {
        val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
        sceneMainMenu?.enable()
        sceneMainMenu?.mainCamera?.enable()

        assignedGameScene.disable()
    }

    fun changeMenuDisplay() {
        isMenuOpen = !isMenuOpen

        if (player != null && isMenuOpen) {
            player!!.freezeLoop = true
        }

        if (player != null && !isMenuOpen) {
            player!!.freezeLoop = false
        }

        if (isMenuOpen) {
            saveButton1.enable()
            saveButton2.enable()
            saveButton3.enable()
            exitButton.enable()
        } else {
            saveButton1.disable()
            saveButton2.disable()
            saveButton3.disable()
            exitButton.disable()
        }
    }

    fun updatePos() {
        clock.updatePos()
        resource.updatePos()
        skillTree.updatePos()
        missionTracker.updatePos()

        val center = assignedGameScene.mainCamera.getCenterPoint()
        saveButton1.setAtCenterOfPoint(center.first, center.second - 220)
        saveButton2.setAtCenterOfPoint(center.first, center.second - 70)
        saveButton3.setAtCenterOfPoint(center.first, center.second + 70)
        exitButton.setAtCenterOfPoint(center.first, center.second + 220)
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}

