package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.KEY
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.scenes.MAIN_MENU_SCENE
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import kotlin.Int

data class InputConfig(
    val action: Int,
    val mouseAction: Int,
    val skip: Int,
    val escape: Int,

    val startWork: Int,
    val openSkillTree: Int,
    val openJournal: Int,
    val openHelp: Int,
    val drinkMonster: Int,

    val moveForward: Int,
    val moveBackward: Int,
    val moveLeft: Int,
    val moveRight: Int,
    val sprint: Int
)

val input = InputConfig(
    action = KEY._F,
    mouseAction = KEY._MOUSE_BUTTON_1,
    skip = KEY._SPACE,
    escape = KEY._ESCAPE,

    startWork = KEY._P,
    openSkillTree = KEY._O,
    openJournal = KEY._J,
    openHelp = KEY._H,
    drinkMonster = KEY._I,

    moveForward = KEY._W,
    moveBackward = KEY._S,
    moveLeft = KEY._A,
    moveRight = KEY._D,
    sprint = KEY._SHIFT,
)

val controlManager = ControlManager()

class ControlManager {
    private var lockBusy = false

    fun lock () {
        lockBusy = true
    }

    fun unlock () {
        lockBusy = false
    }

    fun isPlayerSpeaking(scene: GameScene): Boolean {
        if (scene.name == MAIN_MENU_SCENE) return true
        return dialogManager.isDialogOn
    }
    
    fun isMenuOpen(scene: GameScene): Boolean {
        if (scene.name == MAIN_MENU_SCENE || scene.getGameObject(HUD_NAME) == null) return true
        return (scene.getGameObject(HUD_NAME) as HUD).isAnyMenuOpen()
    }
    
    fun isBusy(scene: GameScene): Boolean {
        return isPlayerSpeaking(scene) || isMenuOpen(scene) || lockBusy
    }
}