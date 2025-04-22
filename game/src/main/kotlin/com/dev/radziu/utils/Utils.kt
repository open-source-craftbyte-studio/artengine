package main.kotlin.com.dev.radziu.utils

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.SchoolDoor
import main.kotlin.com.dev.radziu.objects.StaticObject
import main.kotlin.com.dev.radziu.scenes.SCHOOL_SCENE
import java.util.Timer
import java.util.TimerTask
import kotlin.math.roundToInt
import kotlin.reflect.KClass

var utils = Utils()

class Utils {
    private var playerHeight = 100.0

    fun scaleToHeight(
        scale: Float,
        originalWidth: Int,
        originalHeight: Int
    ): Pair<Int, Int> {
        val targetHeight = (playerHeight * scale).roundToInt()
        val aspectRatio = originalWidth.toDouble() / originalHeight
        val targetWidth = (targetHeight * aspectRatio).roundToInt()
        return Pair(targetWidth, targetHeight)
    }

    fun generatePositionsBetween(
        count: Int,
        startX: Double,
        endX: Double,
        shift: Float = 0.0f
    ): List<Double> {
        if (count < 2) return listOf(startX)
        val step = (endX - startX) / (count - 1)
        val range = endX - startX
        return List(count) { i ->
            val base = startX + i * step
            val variation = pseudoRandomShift(i) * shift * range * 0.5
            base + variation
        }
    }

    fun waitWithoutBlocking(time: Long, fn: () -> Unit) {
        Timer().schedule(object : TimerTask() {
            override fun run() {
                fn()
            }
        }, time)
    }

    private fun pseudoRandomShift(index: Int): Double {
        val hash = (index * 0x45d9f3b) xor ((index * 0x45d9f3b) ushr 16)
        return ((hash % 1000) / 500.0) - 1.0
    }

    fun spawnClasRoom(scene: GameScene, triple: Triple<String, Pair<Int, Int>, Pair<Double, Double>>, klass: KClass<GameObject>) {
        scene.backgroundImage = "/scenes/backgrounds/schoolBG.png"
        val center = scene.mainCamera.getCenterPoint()

        var player = scene.createObject(PLAYER_OBJECT, Player::class)
        player.setAtCenterOfPoint(center.first + 700, center.second + 380)
        player.setMoveBox(
            scene.mainCamera.getTopPosition() + 100,
            scene.mainCamera.getBottomPosition(),
            scene.mainCamera.getLeftPosition(),
            scene.mainCamera.getRightPosition() -50,
        )

        val door = scene.createObject("door", SchoolDoor::class)
        door.setAtCenterOfPoint(center.first + 700, center.second + 300)
        door.directionScene = SCHOOL_SCENE

        val deskPositions = listOf(350.0, -150.0, -750.0)
        deskPositions.forEachIndexed { index, x ->
            val size =  utils.scaleToHeight(0.5f, 366, 246)
            if (index == 2) {
                scene.createObject("PC", klass, center.first + x - 40, center.second - 230)
            } else {
                scene.createObject("desk${index + 1}", StaticObject::class).apply {
                    loadSprite("/static/sdesk.png", size.first, size.second)
                    setAtCenterOfPoint(center.first + x, center.second - 200)
                }
            }

            listOf(0.0, 200.0).forEachIndexed { offsetIndex, yOffset ->
                scene.createObject("desk${index + 4 + offsetIndex * 3}", StaticObject::class).apply {
                    loadSprite("/static/sdesk.png", size.first, size.second)
                    setAtCenterOfPoint(center.first + x, center.second + yOffset)
                }
            }
        }

        listOf(
            Triple("/static/bdesk.png", utils.scaleToHeight(0.7f, 429, 323), Pair(650.0, -200.0)),
            Triple("/static/board.png", utils.scaleToHeight(1.3f, 425, 382), Pair(500.0, -300.0)),
            triple,
        ).forEach { (sprite, size, offset) ->
            scene.createObject(sprite, StaticObject::class).apply {
                loadSprite(sprite,  size.first, size.second)
                setAtCenterOfPoint(center.first + offset.first, center.second + offset.second)
            }
        }

    }
}