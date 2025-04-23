package main.kotlin.com.dev.radziu.objects.pickable

import com.dev.radziu.game
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.saveManager
import kotlin.math.sin

class Book(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var picked = false

    var baseY = y
    private var waveTime = 0.0
    private val waveSpeed = 5f
    private val waveHeight = 15f

    private var speakModule = SpeakModule(this)

    override fun onInit() {
        sprite.set(
            "/objects/book.png",
            70,
            70,
            4,
        )
    }

    override fun earlyUpdate() {
        waveTime += game.deltaTime * waveSpeed
        y = baseY + (waveHeight * sin(waveTime))
    }

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)

        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (inputManager.onPress(input.action) && getDistanceTo(player!!) < 200) {
            speakModule.stopSpeak()
            playerEquipment.isBookPicked = true
            picked = true
            disable()
            return
        }

        speakModule.displayDefault(i18n.T("unique.bookText"))
    }


    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.picked", picked.toString())
    }

    fun load(fileName: String, prefix: String) {
        picked = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.picked") == "true"
        if (picked) disable()
    }
}