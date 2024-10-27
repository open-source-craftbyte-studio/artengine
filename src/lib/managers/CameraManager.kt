package lib.managers

import lib.types.GameCamera
import java.util.*
import kotlin.collections.ArrayList

val cameraManager = CameraManager()

class CameraManager {
    var gameCameras = ArrayList<GameCamera>()

    fun addGameCamera(gameCamera: GameCamera) {
        gameCameras.add(gameCamera)
    }

    @Suppress("unused")
    fun removeGameCamera(gameCamera: GameCamera) {
        gameCameras.remove(gameCamera)
    }

    @Suppress("unused")
    fun getGameCameraByUUID(cameraUUID: UUID): GameCamera? {
        return gameCameras.find {  gameCamera -> gameCamera.id == cameraUUID }
    }
}