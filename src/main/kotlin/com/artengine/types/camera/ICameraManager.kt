package com.artengine.types.camera

import com.artengine.types.camera.impl.Camera
import java.util.UUID

/**
 * Interface that defines the contract for managing game cameras.
 *
 * Implementations of this interface are responsible for storing,
 * adding, removing, and retrieving cameras used in the game world.
 *
 * It is expected that the camera collection is thread-safe if accessed
 * concurrently by multiple game systems.
 */
interface ICameraManager {
    /**
     * Retrieves a snapshot of all currently managed cameras.
     *
     * This method returns an immutable copy of the camera list at the moment
     * of invocation, preventing later modifications from affecting the returned data.
     *
     * @return A `List<Camera>` containing all active cameras at the time of the call.
     */
    fun getCamerasSnapshot(): List<Camera>

    /**
     * Adds a new camera to the game world.
     *
     * Implementations should ensure that duplicate cameras are not added
     * or should define what happens in such a scenario.
     *
     * @param camera The `Camera` instance to be registered.
     */
    fun addGameCamera(camera: Camera)

    /**
     * Removes the specified camera from the game world.
     *
     * If the camera is not present in the manager, this method should do nothing.
     *
     * @param cameraUUID The UUID of the camera to be removed.
     */
    fun removeGameCamera(cameraUUID: UUID)

    /**
     * Retrieves a specific camera based on its unique identifier (UUID).
     *
     * @param cameraUUID The UUID of the camera to look up.
     * @return The `Camera` instance if found, or `null` if no matching camera exists.
     */
    fun getGameCameraByUUID(cameraUUID: UUID): Camera?
}