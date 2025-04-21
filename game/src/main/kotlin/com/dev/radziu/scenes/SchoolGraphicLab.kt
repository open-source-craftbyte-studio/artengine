package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.ui.HUD.HUD
import main.kotlin.com.dev.radziu.utils.utils
import kotlin.reflect.KClass

const val SCHOOL_GRAPHIC_LAB = "school_graphic_scene"

@Suppress("unused")
class SchoolGraphicLabLab : GameScene(SCHOOL_GRAPHIC_LAB) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var hud = createObject("HUD", HUD::class)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            Triple("/static/art.png", utils.scaleToHeight(1.2f, 289, 479), Pair(-500.0, -300.0)),
            GraphicPC::class as KClass<GameObject>
        )

        val center = mainCamera.getCenterPoint()
        createObject("belferGraphic", BelferGraphic::class, center.first + 700, center.second - 230)
        createObject("anastazja", Anastazja::class, center.first -140.0, center.second - 60.0)
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }

    fun save(fileName: String) {}
    fun load(fileName: String) {}
}