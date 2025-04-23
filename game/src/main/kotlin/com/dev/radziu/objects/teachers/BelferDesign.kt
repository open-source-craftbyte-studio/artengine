package main.kotlin.com.dev.radziu.objects.teachers

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.Teacher
import main.kotlin.com.dev.radziu.services.*

class BelferDesign(name: String, scene: GameScene) : Teacher(name, scene) {
    override fun onInit() {
        super.onInit()
        sprite.set(
            "/objects/belferDesign.png",
            53,
            109,
            4,
        )
    }

    override fun update() {
        super.update()

        iterateMissions(learningManager.learnedDesign, listOf(
            Triple(missionManager.getMission(mission13.id), "design1", mission16),
            Triple(missionManager.getMission(mission16.id), "design2", mission19),
            Triple(missionManager.getMission(mission19.id), "design3", null)
        ))

        speakModule.displayDefault(i18n.T("unique.belferDesignText"))
    }
}