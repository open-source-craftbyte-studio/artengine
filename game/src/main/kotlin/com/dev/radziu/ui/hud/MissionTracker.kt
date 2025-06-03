package main.kotlin.com.dev.radziu.ui.hud

import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import com.dev.radziu.types.`object`.TextOverflowStyle
import com.dev.radziu.types.`object`.VerticalAlignment
import main.kotlin.com.dev.radziu.services.Mission
import main.kotlin.com.dev.radziu.services.missionManager
import java.awt.Color
import java.awt.font.TextAttribute
import kotlinx.serialization.json.Json
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer
import java.awt.Cursor

class MissionTracker(name: String, scene: GameScene) : GameObject(name, scene) {
    private val top = assignedGameScene.createObject("topJournal", GameObject::class)
    private val side = assignedGameScene.createObject("sideJournal", GameObject::class)
    private val scroll = assignedGameScene.createObject("scrollJournal", GameObject::class)
    private val scrollButton = assignedGameScene.createObject("scrollButtonJournal", GameObject::class)
    private var missionDescription = assignedGameScene.createObject("mission_description", TextHUD::class)

    private var missionTexts: MutableList<TextHUD> = mutableListOf()
    private var missionBGs: MutableList<GameObject> = mutableListOf()

    private val scrollHistory = mutableListOf<Int>()
    private val maxHistorySize = 20
    private var isOver = false
    private val maxOffset = 440
    private var offset = 0
    private var buttonOffset = 0

    private var cacheMissions: MutableList<Mission> = mutableListOf()

    init {
        top.sprite.set(
            "/ui/Mission/top652x71.png",
            652,
            71,
            400,
        )

        sprite.set(
            "/ui/Mission/main654x510.png",
            654,
            510,
            400,
        )

        side.sprite.set(
            "/ui/Mission/side278x510.png",
            278,
            510,
            400,
        )

        scroll.sprite.set(
            "/ui/Mission/scroll13x444.png",
            13,
            474,
            401,
        )

        scrollButton.sprite.set(
            "/ui/Mission/scrollB13x32.png",
            13,
            32,
            402,
        )

        missionDescription.set("", HorizontalAlignment.LEFT, 250, 24)
        missionDescription.text.overflowStyle = TextOverflowStyle.WRAP
        missionDescription.text.color = Color.BLACK
        missionDescription.height = 440

        scroll.disable()
        scrollButton.disable()
        top.disable()
        side.disable()
    }

    override fun onEnable() {
        top.enable()
        scroll.enable()
        scrollButton.enable()
        updateMissions()

        missionTexts.forEach { mission -> mission.enable() }
        missionBGs.forEach { mission -> mission.enable() }
    }

    override fun onDisable() {
        gameCanvas.setNewCursor(Cursor.getDefaultCursor())
        missionTexts.forEach { mission -> mission.disable() }
        missionBGs.forEach { mission -> mission.disable() }
        top.disable()
        side.disable()
        scroll.disable()
        scrollButton.disable()
        missionDescription.disable()
        resetAllMissionBGOpacity()
    }

    override fun earlyUpdate() {
        if (!isOver) return
        val scrollDirection = when {
            inputManager.isScrollingDown() -> -1
            inputManager.isScrollingUp() -> 1
            else -> 0
        }

        scrollHistory.add(scrollDirection)

        if (scrollHistory.size > maxHistorySize) {
            scrollHistory.removeAt(0)
        }

        val effectiveScrollDirection = if (scrollDirection == 0) scrollHistory.lastOrNull { it != 0 } ?: 0 else scrollDirection
        if (scrollHistory.any { it != 0 }) {
            if (effectiveScrollDirection < 0) {
                offset -= 4
            } else if (effectiveScrollDirection > 0) {
                offset += 4
            }
        }

        val missionHeight = 80
        val missionsOnPage = 6

        var bottomOffset = 0
        missionManager.missions.forEach { _ -> bottomOffset -= missionHeight}
        bottomOffset += missionHeight *missionsOnPage

        if (offset < bottomOffset ) offset = bottomOffset
        if (offset > 0 ) offset = 0

        buttonOffset = if (bottomOffset < 0) {
            val range = bottomOffset..0
            val progress = 1 - (offset - range.first).toFloat() / (range.last - range.first)
            (progress * maxOffset).toInt()
        } else {
            0
        }
    }

    override fun onMouseOver() {
        isOver = true
    }

    override fun onMouseLeave() {
        isOver = false
    }

    private fun updateMissions() {
        if (!isEnabled()) return

        val currentMissionsString = Json.encodeToString(missionManager.missions)
        val cacheMissionsString = Json.encodeToString(cacheMissions)

        if (currentMissionsString == cacheMissionsString) return

        cacheMissions = missionManager.missions.map { it.deepCopy() }.toMutableList()

        missionTexts.forEach { mission -> mission.destroy() }
        missionTexts = mutableListOf()

        missionBGs.forEach { mission -> mission.destroy() }
        missionBGs = mutableListOf()

        missionManager.missions.forEach { mission -> createMission(mission) }
    }


    fun resetAllMissionBGOpacity() {
        for (id in 0..20) {
            val obj = assignedGameScene.getGameObject("mission_bg_$id")
            if (obj != null) {
                obj.sprite.opacity = 1.0f
            }
        }
    }


    private fun createMission(missionEntity: Mission) {
        val missionBG = object : GameObject("mission_bg_${missionEntity.id}", assignedGameScene) {
            override fun onMouseOver() {
                if (!enabled) return
                gameCanvas.setNewCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR))
                if (inputManager.onMousePress(input.mouseAction)) {
                    try {
                        resetAllMissionBGOpacity()
                        this.sprite.opacity = 0.6f
                        soundMixer.playButtonClickSound()
                        side.enable()
                        val line = " ".repeat(100)
                        missionDescription.textUpdate(i18n.t(missionEntity.text) + "\n$line\n$line\n"  + i18n.t(missionEntity.description))
                        missionDescription.enable()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }

            override fun onMouseEnter() {
                soundMixer.playButtonHoverSound()
            }

            override fun onMouseLeave() {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
            }
        }
        assignedGameScene.gameObjects.add(missionBG)
        missionBG.sprite.set(
            "/ui/Mission/${missionEntity.type}577x60.png",
            577,
            60,
            402,
        )
        missionBG.sprite.clipOverflow = true
        missionBG.sprite.clipTop = 190
        missionBG.sprite.clipBottom = 290
        missionBG.sprite.clipLeft = 480
        missionBG.sprite.clipRight = 140

        val missionText = assignedGameScene.createObject("mission_text_${missionEntity.id}", TextHUD::class)
        missionText.set(i18n.t(missionEntity.text), HorizontalAlignment.LEFT, 500)
        missionText.height = 92
        missionText.text.overflowStyle = TextOverflowStyle.WRAP
        missionText.text.verticalAlignment = VerticalAlignment.MIDDLE
        missionText.text.color = Color.BLACK

        missionText.text.clipOverflow = true
        missionText.text.clipTop = 190
        missionText.text.clipBottom = 290
        missionText.text.clipLeft = 480
        missionText.text.clipRight = 120

        if (missionEntity.done) {
            missionText.text.color = Color.GREEN
            missionText.text.font = missionText.text.font?.deriveFont(
                mapOf(TextAttribute.STRIKETHROUGH to TextAttribute.STRIKETHROUGH_ON)
            )
        }

        missionTexts.add(missionText)
        missionBGs.add(missionBG)

        if (!isEnabled()) {
            missionBG.disable()
            missionText.disable()
        }
    }

    fun updatePos() {
        if (!isEnabled()) return

        val center = assignedGameScene.mainCamera.getCenterPoint()
        top.setAtCenterOfPoint(
            center.first - 170,
            center.second - 260,
        )
        setAtCenterOfPoint(
            center.first - 170,
            center.second + 50,
        )
        side.setAtCenterOfPoint(
            center.first + 320,
            center.second + 50,
        )
        missionDescription.setAtCenterOfPoint(
            center.first + 320,
            center.second + 40,
        )
        scroll.setAtCenterOfPoint(
            center.first + 130,
            center.second + 45,
        )
        scrollButton.setAtCenterOfPoint(
            center.first + 130,
            center.second - 175  + buttonOffset,
        )

        val step = 80
        var startX = (x + width / 2) - 15
        var startY = (y + height / 2) - 200 + offset
        missionBGs.forEach { mission ->
            mission.setAtCenterOfPoint(startX, startY)
            startY += step

            if (isEnabled() && !mission.isEnabled()) mission.enable()
            if (!isEnabled() && mission.isEnabled()) mission.disable()
        }

        startX = (x + width / 2) + 35
        startY = (y + height / 2) - 200 + offset
        missionTexts.forEach { mission ->
            mission.setAtCenterOfPoint(startX, startY)
            startY += step

            if (isEnabled() && !mission.isEnabled()) mission.enable()
            if (!isEnabled() && mission.isEnabled()) mission.disable()
        }
    }
}

