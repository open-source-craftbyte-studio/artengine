package main.kotlin.com.dev.radziu.objects.teachers

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.custom.Teacher
import main.kotlin.com.dev.radziu.services.*

class BelferProgramming(name: String, scene: GameScene) : Teacher(name, scene) {
    override fun onInit() {
        super.onInit()
        sprite.set(
            "/objects/belferProgramming.png",
            46,
            109,
            4,
        )
    }

    override fun update() {
        super.update()

        iterateMissions(learningManager.learnedProgramming, listOf(
            Triple(missionManager.getMission(mission12.id), "programming1", mission15),
            Triple(missionManager.getMission(mission15.id), "programming2", mission18),
            Triple(missionManager.getMission(mission18.id), "programming3", null)
        ))

        speakModule.displayDefault(i18n.t("unique.belferProgrammingText"))
    }
}