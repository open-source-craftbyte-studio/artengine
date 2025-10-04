package com.artengine.types.camera.impl

import java.util.*
import java.util.concurrent.ConcurrentLinkedQueue
import com.artengine.types.camera.ICameraManager

@Suppress("unused")
class CameraManager: ICameraManager {
    private val cameras = ConcurrentLinkedQueue<Camera>()

    override fun getCamerasSnapshot(): List<Camera> = cameras.toList()

    override fun getGameCameraByUUID(cameraUUID: UUID): Camera? = cameras.find { camera -> camera.getId() == cameraUUID }

    override fun addGameCamera(camera: Camera) {
        cameras.add(camera)
    }

    override fun removeGameCamera(cameraUUID: UUID) {
        getGameCameraByUUID(cameraUUID)?.let {
            cameras.remove(it)
        }
    }
}