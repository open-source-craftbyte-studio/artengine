package com.dev.radziu.lib.managers

import com.dev.radziu.lib.types.GameCamera
import java.util.*
import java.util.concurrent.ConcurrentLinkedQueue

val cameraManager = CameraManager()

@Suppress("unused")
class CameraManager {
    var gameCameras = ConcurrentLinkedQueue<GameCamera>()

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