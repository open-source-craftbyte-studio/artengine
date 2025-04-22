package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.*
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.utils
import kotlin.reflect.KClass

const val SCHOOL_DESIGN_LAB = "school_design_scene"

@Suppress("unused")
class SchoolDesignLab : GameScene(SCHOOL_DESIGN_LAB) {
    private var musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")
    private var hud = createObject(HUD_NAME, HUD::class)

    override fun onInit() {
        utils.spawnClasRoom(
            this,
            Triple("/static/skeleton.png", utils.scaleToHeight(1.2f, 145, 464), Pair(-500.0, -300.0)),
            DesignPC::class as KClass<GameObject>
        )

        val center = mainCamera.getCenterPoint()
        createObject("belferDesgin", BelferDesign::class, center.first + 700, center.second - 230)
        createObject("alex", Alex::class, center.first - 140.0, center.second - 60.0)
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