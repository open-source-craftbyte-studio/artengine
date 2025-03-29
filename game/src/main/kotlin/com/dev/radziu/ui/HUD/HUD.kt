package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.CloseHUD
import main.kotlin.com.dev.radziu.custom.EndGame
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import ui.HUD.Note

class HUD(name: String, scene: GameScene) : GameObject(name, scene) {
    var player: Player? = null
    val clock = assignedGameScene.createObject("clockHUD", Clock::class)
    val resource = assignedGameScene.createObject("resourceHUD", Resource::class)
    val skillTree = assignedGameScene.createObject("skillTreeHUD", SkillTree::class)
    val missionTracker = assignedGameScene.createObject("missionTrackerHUD", MissionTracker::class)
    val end = assignedGameScene.createObject("endHUD", End::class)
    val learn = assignedGameScene.createObject("learnHUD", Learn::class)
    val popup = assignedGameScene.createObject("popupHUD", Popup::class)
    val note = assignedGameScene.createObject("popupHUD", Note::class)

    var isMenuOpen = false
    val saveButton1 = assignedGameScene.createObject("saveMock1", MainMenuButton::class)
    val saveButton2 = assignedGameScene.createObject("saveMock2", MainMenuButton::class)
    val saveButton3 = assignedGameScene.createObject("saveMock3", MainMenuButton::class)
    val exitButton = assignedGameScene.createObject("saveMock4", MainMenuButton::class)

    private val buttonHeight = 100
    private val buttonWidth = 600

    private var closeHUDHandler: ((CloseHUD) -> Unit)? = null
    private var endGameHandler: ((EndGame) -> Unit)? = null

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
        if (closeHUDHandler == null) {
            closeHUDHandler = { event: CloseHUD -> closeAll() }
            eventManager.subscribe(CloseHUD::class.java, closeHUDHandler!!)
        }

        if (endGameHandler == null) {
            endGameHandler = { event: EndGame -> endGame() }
            eventManager.subscribe(EndGame::class.java, endGameHandler!!)
        }

        timeManager.startTimeLoop()
        skillTree.disable()
        missionTracker.disable()
        end.disable()
        learn.disable()
        popup.enable()
        note.enable()
    }

    override fun onDisable() {
        closeHUDHandler?.let {
            eventManager.unsubscribe(CloseHUD::class.java, it)
            closeHUDHandler = null
        }

        endGameHandler?.let {
            eventManager.unsubscribe(EndGame::class.java, it)
            endGameHandler = null
        }

        timeManager.stopTimeLoop()
        popup.disable()
        note.disable()
    }

    override fun update() {
        // TODO bug on frezze when dialog is running you can open sth and del freeze
        if (assignedGameScene.name == MAIN_MENU_SCENE) return

        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (!isAnyMenuOpen() || skillTree.isEnabled()) {
            if (inputManager.onPress(KEY._O)) {
                if (skillTree.isEnabled()) {
                    skillTree.disable()
                    player!!.freezeLoop = false
                } else {
                    closeAll()
                    player!!.freezeLoop = true
                    skillTree.enable()
                }
            }

            if (inputManager.onPress(KEY._J)) {
                if (missionTracker.isEnabled()) {
                    missionTracker.disable()
                    player!!.freezeLoop = false
                } else {
                    closeAll()
                    player!!.freezeLoop = true
                    missionTracker.enable()
                }
            }
        }

        if (inputManager.onPress(KEY._ESCAPE)) {
            if (isAnyMenuOpen()) {
                player!!.freezeLoop = false
                closeAll()
            } else {
                changeMenuDisplay()
            }
        }

        if (inputManager.onPress(KEY._C)) {
            eventManager.emit(OpenNote("Jesteś Nikodem. Zaczynasz rok szkolny. Poruszasz się wsad. Otwórz panel zadań 'J'. Spotkaj się z dziekanem. Powodzenia."))
        }
    }

    fun endGame() {
        if (player == null) player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
        if (player != null) player!!.freezeLoop = true
        end.enable()
    }

    fun isAnyMenuOpen(): Boolean {
        return isMenuOpen || missionTracker.isEnabled() || skillTree.isEnabled() || end.isEnabled() || learn.isEnabled()
    }

    fun closeAll() {
        if (isMenuOpen) changeMenuDisplay()
        missionTracker.disable()
        skillTree.disable()
        learn.disable()
        end.disable()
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
        end.updatePos()
        learn.updatePos()
        note.updatePos()

        val center = assignedGameScene.mainCamera.getCenterPoint()
        saveButton1.setAtCenterOfPoint(center.first, center.second - 220)
        saveButton2.setAtCenterOfPoint(center.first, center.second - 70)
        saveButton3.setAtCenterOfPoint(center.first, center.second + 70)
        exitButton.setAtCenterOfPoint(center.first, center.second + 220)
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}

