package com.artengine.types.camera.impl

import com.artengine.types.camera.ICameraManager
import java.util.*
import java.util.concurrent.ConcurrentLinkedQueue

@Suppress("unused")
class CameraManager: ICameraManager {
    private val cameras = ConcurrentLinkedQueue<Camera>()

    override fun getCamerasSnapshot(): List<Camera> {
        return cameras.toList()
    }

    override fun addGameCamera(camera: Camera) {
        cameras.add(camera)
    }

    override fun removeGameCamera(cameraUUID: UUID) {
        getGameCameraByUUID(cameraUUID)?.let {
            cameras.remove(it)
        }
    }

    override fun getGameCameraByUUID(cameraUUID: UUID): Camera? {
        return cameras.find { camera -> camera.getId() == cameraUUID }
    }
}