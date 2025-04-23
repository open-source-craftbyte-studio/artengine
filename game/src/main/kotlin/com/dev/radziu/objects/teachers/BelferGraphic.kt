package main.kotlin.com.dev.radziu.objects.teachers

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.Teacher
import main.kotlin.com.dev.radziu.services.*

class BelferGraphic(name: String, scene: GameScene) : Teacher(name, scene) {
    override fun onInit() {
        super.onInit()
        sprite.set(
            "/objects/belferGraphic.png",
            59,
            109,
            4,
        )
    }

    override fun update() {
        super.update()

        iterateMissions(learningManager.learnedGraphics, listOf(
            Triple(missionManager.getMission(mission11.id), "graphic1", mission14),
            Triple(missionManager.getMission(mission14.id), "graphic2", mission17),
            Triple(missionManager.getMission(mission17.id), "graphic3", null)
        ))

        speakModule.displayDefault(i18n.T("unique.belferGraphicText"))
    }
}