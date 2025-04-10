package ui.HUD

import com.dev.radziu.managers.eventManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import main.kotlin.com.dev.radziu.custom.OpenNote
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.ui.HUD.TextHUD

class Note(name: String, scene: GameScene) : GameObject(name, scene) {
    var player: Player? = null
    private val main = assignedGameScene.createObject("main", GameObject::class)
    private var noteText = assignedGameScene.createObject("noteText", TextHUD::class)
    private val exitText = assignedGameScene.createObject("exitText", TextHUD::class)

    var noteMessageHandler: ((OpenNote) -> Unit)? = null

    init {
        main.sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        noteText.set("", HorizontalAlignment.LEFT, 500, 30)
        noteText.text.overflowStyle = TextOverflowStyle.WRAP
        noteText.height = 450

        exitText.set("( press ESC to close )", HorizontalAlignment.CENTER, 500, 25)

        main.disable()
        noteText.disable()
        exitText.disable()
    }

    override fun onEnable() {
        if (noteMessageHandler == null) {
            noteMessageHandler = { event: OpenNote ->
                if (assignedGameScene.enabled) {
                    main.enable()
                    noteText.enable()
                    exitText.enable()
                    noteText.textUpdate(event.message)
                    player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
                    if (player != null) {
                        player!!.freezeLoop = true
                    }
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
        exitText.disable()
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
            center.second + 40,
        )

        exitText.setAtCenterOfPoint(
            center.first,
            center.second + 200,
        )
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}