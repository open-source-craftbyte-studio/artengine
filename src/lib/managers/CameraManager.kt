package lib.managers

import lib.types.GameCamera
import java.util.*
import kotlin.collections.ArrayList

val cameraManager = CameraManager()

@Suppress("unused")
class CameraManager {
    var gameCameras = ArrayList<GameCamera>()

    fun addGameCamera(gameCamera: GameCamera) {
        gameCameras.add(gameCamera)
    }

    fun removeGameCamera(gameCamera: GameCamera) {
        gameCameras.remove(gameCamera)
    }

    fun getGameCameraByUUID(cameraUUID: UUID): GameCamera? {
        return gameCameras.find {  gameCamera -> gameCamera.id == cameraUUID }
    }
}