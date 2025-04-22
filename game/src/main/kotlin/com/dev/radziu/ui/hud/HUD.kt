package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.CloseHUD
import main.kotlin.com.dev.radziu.custom.EndGame
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard

var HUD_NAME = "HUD"
class HUD(name: String, scene: GameScene) : GameObject(name, scene) {
    private val transitionBoard = assignedGameScene.createObject(TRANSITION_BOARD_OBJECT, TransitionBoard::class, 0.0, 0.0, false)
    private val clock = assignedGameScene.createObject("clockHUD", Clock::class)
    private val resource = assignedGameScene.createObject("resourceHUD", Resource::class)
    private val skillTree = assignedGameScene.createObject("skillTreeHUD", SkillTree::class)
    private val missionTracker = assignedGameScene.createObject("missionTrackerHUD", MissionTracker::class)
    private val end = assignedGameScene.createObject("endHUD", End::class)
    private val learn = assignedGameScene.createObject("learnHUD", Learn::class)
    private val popup = assignedGameScene.createObject("popupHUD", Popup::class)
    private val note = assignedGameScene.createObject("popupHUD", Note::class)

    private val saveButton1 = assignedGameScene.createObject("saveMock1", MainMenuButton::class)
    private val saveButton2 = assignedGameScene.createObject("saveMock2", MainMenuButton::class)
    private val saveButton3 = assignedGameScene.createObject("saveMock3", MainMenuButton::class)
    private val exitButton = assignedGameScene.createObject("saveMock4", MainMenuButton::class)
    var isMenuOpen = false

    private val buttonHeight = 100
    private val buttonWidth = 600

    private var closeHUDHandler: ((CloseHUD) -> Unit)? = null
    private var endGameHandler: ((EndGame) -> Unit)? = null

    init {
        saveButton1.disable()
        saveButton1.setData("Save 1", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                saveManager.saveGame("save1")
                changeMenuDisplay()
            }
        }
        saveButton2.disable()
        saveButton2.setData("Save 2", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                saveManager.saveGame("save2")
                changeMenuDisplay()
            }
        }
        saveButton3.disable()
        saveButton3.setData("Save 3", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
                saveManager.saveGame("save3")
                changeMenuDisplay()
            }
        }
        exitButton.disable()
        exitButton.setData("Exit", buttonHeight, buttonWidth) {
            if (inputManager.onMousePress(input.mouseAction)) {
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

    override fun earlyUpdate() {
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

    override fun update() {
        if (controlManager.isPlayerSpeaking(assignedGameScene)) return

        if (isAnyMenuOpen()) {
            if (inputManager.onPress(input.escape)) closeAll()
            if (inputManager.onPress(input.openSkillTree)) skillTree.disable()
            if (inputManager.onPress(input.openJournal)) missionTracker.disable()
        } else {
            if (inputManager.onPress(input.escape)) changeMenuDisplay()
            if (inputManager.onPress(input.openSkillTree)) closeAll{skillTree.enable()}
            if (inputManager.onPress(input.openJournal)) closeAll{missionTracker.enable()}
        }
    }

    fun startTransition(text: String, callback: (() -> Unit)? = null) {
        controlManager.lock()
        transitionBoard.enable()
        transitionBoard.fadeInTransition(text) {
            Thread.sleep(2000)
            callback?.invoke()
            transitionBoard.fadeOutTransition {
                transitionBoard.disable()
                controlManager.unlock()
            }
        }
    }

    fun endGame() {
        closeAll{end.enable()}
    }

    fun isAnyMenuOpen(): Boolean {
        return isMenuOpen
                || missionTracker.isEnabled()
                || skillTree.isEnabled()
                || end.isEnabled()
                || learn.isEnabled()
                || note.main.isEnabled()
    }

    fun closeAll(callback: (() -> Unit)? = null) {
        if (isMenuOpen) changeMenuDisplay()
        missionTracker.disable()
        skillTree.disable()
        learn.disable()
        end.disable()
        note.disable()
        callback?.invoke()
    }

    fun exit() {
        val sceneMainMenu = sceneManager.getSceneByName(MAIN_MENU_SCENE)
        sceneMainMenu?.enable()
        sceneMainMenu?.mainCamera?.enable()

        assignedGameScene.disable()
    }

    fun changeMenuDisplay() {
        isMenuOpen = !isMenuOpen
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

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}

