package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class SkillTree(name: String, scene: GameScene) : GameObject(name, scene) {
    var lvl = assignedGameScene.createObject("lvl", TextHUD::class)
    var skillPoints = assignedGameScene.createObject("skillPoints", TextHUD::class)
    var experience  = assignedGameScene.createObject("expxx", TextHUD::class)
    var energyLvl = assignedGameScene.createObject("energyLvl", TextHUD::class)
    var learningLvl = assignedGameScene.createObject("learningLvl", TextHUD::class)
    var programmingLvl = assignedGameScene.createObject("programmingLvl", TextHUD::class)
    var graphicsLvl = assignedGameScene.createObject("graphicsLvl", TextHUD::class)
    var gameDesginSkillsLvl = assignedGameScene.createObject("socialSkillsLvl", TextHUD::class)
    var workLvl = assignedGameScene.createObject("workLvl", TextHUD::class)
    val upgradeEnergyLvl = assignedGameScene.createObject("upgradeEnergyBtn", SkillTreeBtn::class)
    val upgradeLearningLvl = assignedGameScene.createObject("upgradeEnergyBtn", SkillTreeBtn::class)
    val upgradeProgrammingLvl = assignedGameScene.createObject("upgradeEnergyBtn", SkillTreeBtn::class)
    val upgradeGraphicsLvl = assignedGameScene.createObject("upgradeEnergyBtn", SkillTreeBtn::class)
    val upgradeGameDesignSkillsLvl = assignedGameScene.createObject("upgradeEnergyBtn", SkillTreeBtn::class)
    val upgradeWorkLvl = assignedGameScene.createObject("upgradeWorkBtn", SkillTreeBtn::class)

    init {
        sprite.set(
            "/ui/spbg.png",
            654,
            510,
            400,
        )

        skillPoints.set("", HorizontalAlignment.LEFT, 500, 36)
        experience.set("", HorizontalAlignment.LEFT, 500, 36)
        lvl.set("", HorizontalAlignment.LEFT, 500, 36)
        energyLvl.set("", HorizontalAlignment.LEFT, 500, 30)
        learningLvl.set("", HorizontalAlignment.LEFT, 500, 30)
        programmingLvl.set("", HorizontalAlignment.LEFT, 500, 30)
        graphicsLvl.set("", HorizontalAlignment.LEFT, 500, 30)
        gameDesginSkillsLvl.set("", HorizontalAlignment.LEFT, 500, 30)
        workLvl.set("", HorizontalAlignment.LEFT, 500, 30)

        upgradeEnergyLvl.method = { playerStats.skillTree.levelUpEnergy() }
        upgradeLearningLvl.method = { playerStats.skillTree.levelUpLearning() }
        upgradeProgrammingLvl.method = { playerStats.skillTree.levelUpProgramming() }
        upgradeGraphicsLvl.method = { playerStats.skillTree.levelUpGraphics() }
        upgradeGameDesignSkillsLvl.method = { playerStats.skillTree.levelUpGameDesign() }
        upgradeWorkLvl.method = { playerStats.skillTree.levelUpWork() }
    }

    override fun update() {
        skillPoints.textUpdate("Free SP: ${playerStats.skillTree.skillPoints}")
        experience.textUpdate("EXP: ${playerStats.currentExp}/${playerStats.neededExp}")
        lvl.textUpdate("LVL:  ${playerStats.level}")
        energyLvl.textUpdate("Energy: ${playerStats.skillTree.energyLvl}")
        learningLvl.textUpdate("Learning: ${playerStats.skillTree.learningLvl}")
        programmingLvl.textUpdate("Programming LVL: ${playerStats.skillTree.programmingLvl}")
        graphicsLvl.textUpdate("Graphics LVL: ${playerStats.skillTree.graphicsLvl}")
        gameDesginSkillsLvl.textUpdate("Game Design LVL: ${playerStats.skillTree.gameDesignLvl}")
        workLvl.textUpdate("Hardworking: ${playerStats.skillTree.workLvl}")
    }

    override fun onDisable() {
        skillPoints.disable()
        experience.disable()
        lvl.disable()
        energyLvl.disable()
        learningLvl.disable()
        programmingLvl.disable()
        graphicsLvl.disable()
        gameDesginSkillsLvl.disable()
        upgradeEnergyLvl.disable()
        upgradeLearningLvl.disable()
        upgradeProgrammingLvl.disable()
        upgradeGraphicsLvl.disable()
        upgradeGameDesignSkillsLvl.disable()
        workLvl.disable()
        upgradeWorkLvl.disable()
    }

    override fun onEnable() {
        skillPoints.enable()
        experience.enable()
        lvl.enable()
        energyLvl.enable()
        learningLvl.enable()
        programmingLvl.enable()
        graphicsLvl.enable()
        gameDesginSkillsLvl.enable()
        upgradeEnergyLvl.enable()
        upgradeLearningLvl.enable()
        upgradeProgrammingLvl.enable()
        upgradeGraphicsLvl.enable()
        upgradeGameDesignSkillsLvl.enable()
        workLvl.enable()
        upgradeWorkLvl.enable()
    }

    fun updatePos() {
        var center = assignedGameScene.mainCamera.getCenterPoint()
        setAtCenterOfPoint(
            center.first,
            center.second
        )

        val startTextX = (x + width / 2) + 15
        val startButtonX = ( x + width / 2) + 215
        var startY = (y + height / 2) - 200
        val step = 50

        lvl.setAtCenterOfPoint(startTextX, startY)
        startY += step - 20
        experience.setAtCenterOfPoint(startTextX, startY)
        startY += step - 20
        skillPoints.setAtCenterOfPoint(startTextX, startY)
        startY += step + 20

        energyLvl.setAtCenterOfPoint(startTextX , startY + 6)
        upgradeEnergyLvl.setAtCenterOfPoint(startButtonX, startY)
        startY += step
        workLvl.setAtCenterOfPoint(startTextX , startY + 6)
        upgradeWorkLvl.setAtCenterOfPoint(startButtonX, startY)
        startY += step
        learningLvl.setAtCenterOfPoint(startTextX, startY + 6)
        upgradeLearningLvl.setAtCenterOfPoint(startButtonX, startY)
        startY += step
        programmingLvl.setAtCenterOfPoint(startTextX, startY + 6)
        upgradeProgrammingLvl.setAtCenterOfPoint(startButtonX, startY)
        startY += step
        graphicsLvl.setAtCenterOfPoint(startTextX, startY+ 6)
        upgradeGraphicsLvl.setAtCenterOfPoint(startButtonX, startY)
        startY += step
        gameDesginSkillsLvl.setAtCenterOfPoint(startTextX, startY+ 6)
        upgradeGameDesignSkillsLvl.setAtCenterOfPoint(startButtonX, startY)
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}

