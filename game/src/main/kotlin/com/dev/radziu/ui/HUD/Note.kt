package ui.HUD

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.ui.HUD.TextHUD
import main.kotlin.com.dev.radziu.ui.MainMenuButton

class Note(name: String, scene: GameScene) : GameObject(name, scene) {
    private val exit = assignedGameScene.createObject("exit", MainMenuButton::class)
    private val main = assignedGameScene.createObject("main", GameObject::class)
    private var noteText = assignedGameScene.createObject("noteText", TextHUD::class)

    var noteMessageHandler: ((OpenNote) -> Unit)? = null

    init {
        main.sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        exit.setData("Exit", 60, 500) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                main.disable()
                exit.disable()
                noteText.disable()
            }
        }

        noteText.set("", HorizontalAlignment.LEFT, 500, 25)
        noteText.text.overflowStyle = TextOverflowStyle.WRAP
        noteText.height = 450

        noteText.disable()
        main.disable()
        exit.disable()
    }

    override fun onEnable() {
        if (noteMessageHandler == null) {
            noteMessageHandler = { event: OpenNote ->
                if (assignedGameScene.enabled) {
                    main.enable()
                    noteText.enable()
                    exit.enable()
                    noteText.textUpdate(event.message)
                }
            }
            eventManager.subscribe(OpenNote::class.java, noteMessageHandler!!)
        }
    }

    override fun onDisable() {
        noteMessageHandler?.let {
            eventManager.unsubscribe(OpenNote::class.java, it)
            noteMessageHandler = null
        }

        noteText.disable()
        main.disable()
        exit.disable()
    }


    fun updatePos() {
        if (!isEnabled()) return

        val center = assignedGameScene.mainCamera.getCenterPoint()
        main.setAtCenterOfPoint(
            center.first,
            center.second,
        )

        noteText.setAtCenterOfPoint(
            center.first,
            center.second,
        )

        exit.setAtCenterOfPoint(
            center.first,
            center.second + 200,
        )
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}