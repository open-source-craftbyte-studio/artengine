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
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.utils.utils
import kotlin.math.sin

class DesignBoard(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
    private var player: Player? = null
    private var picked = false

    private var waveTime = 0.0
    private val waveSpeed = 5f
    private val waveHeight = 15f
    var baseY = y

    override fun onInit() {
        sprite.set(
            "/objects/design_board.png",
            80,
            80,
            4,
        )
    }

    override fun earlyUpdate() {
        waveTime += game.deltaTime * waveSpeed
        y = baseY + (waveHeight * sin(waveTime))
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)

        if (inputManager.onPress(input.action) && getDistanceTo(player!!) <= 200) {
            playerEquipment.isDesignBoardPicked = true
            picked = true
            speakModule.stopSpeak()
            soundMixer.playPickSound()
            disable()
            return
        }

        speakModule.displayDefault(i18n.t("unique.designBoardText"))
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.picked", picked.toString())
    }

    fun load(fileName: String, prefix: String) {
        picked = saveManager.loadData(fileName, "${prefix}.game_objects.${name}.picked") == "true"
        if (picked) disable()
    }
}