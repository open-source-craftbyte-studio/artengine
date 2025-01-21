package main.kotlin.com.dev.radziu.services
import com.dev.radziu.managers.sceneManager
import kotlinx.serialization.*
import kotlinx.serialization.json.*
import java.io.File

val saveManager: SaveManager = SaveManager()

@Serializable
data class SaveData(var data: MutableMap<String, JsonElement> = mutableMapOf())

class SaveManager {
    private val savesDirectory: String = "saves";

    init {
        val dir = File(savesDirectory)
        if (!dir.exists()) {
            dir.mkdirs()
        }
    }

    fun createSave(saveName: String): Boolean {
        val saveFile = File("$savesDirectory/$saveName.json")
        if (!saveFile.exists()) {
            saveFile.createNewFile()
        }
        saveFile.writeText(Json.encodeToString(SaveData()))
        return true
    }

    fun countSaves(): Int {
        return File(savesDirectory).listFiles { _, name ->
            name.endsWith(".json")
        }?.size ?: 0
    }

    fun listSaves(): List<String> {
        return File(savesDirectory).listFiles { _, name ->
            name.endsWith(".json")
        }?.map { it.nameWithoutExtension } ?: emptyList()
    }

    fun saveData(saveName: String, key: String, value: String) {
        val saveFile = File("$savesDirectory/$saveName.json")
        if (!saveFile.exists()) throw Exception("Save $saveName does not exist")

        val saveData = Json.decodeFromString<SaveData>(saveFile.readText())
        val keys = key.split(".")
        var current: MutableMap<String, JsonElement> = saveData.data

        val parents = mutableListOf<Pair<String, MutableMap<String, JsonElement>>>()

        for (i in 0 until keys.size - 1) {
            val subKey = keys[i]

            if (current[subKey] !is JsonObject) {
                current[subKey] = JsonObject(mutableMapOf())
            }

            parents.add(subKey to current)

            current = (current[subKey] as JsonObject).toMutableMap()
        }

        current[keys.last()] = Json.encodeToJsonElement(value)

        for (i in parents.size - 1 downTo 0) {
            val (subKey, parent) = parents[i]
            parent[subKey] = JsonObject(current)
            current = parent
        }

        saveData.data = current
        saveFile.writeText(Json.encodeToString(saveData))
    }

    @OptIn(InternalSerializationApi::class)
    fun loadData(saveName: String, key: String): String? {
        val saveFile = File("$savesDirectory/$saveName.json")
        if (!saveFile.exists()) throw Exception("Save $saveName does not exist")

        val saveData = Json.decodeFromString<SaveData>(saveFile.readText())
        val keys = key.split(".")
        var current: JsonElement? = saveData.data[keys[0]]

        for (i in 1 until keys.size) {
            current = (current as? JsonObject)?.get(keys[i])
        }

        return current?.let { Json.decodeFromString(String::class.serializer(), it.toString()) }
    }

    fun saveGame(fileName: String) {
        createSave(fileName)
        sceneManager.gameScenes.forEach { scene ->
            try {
                val loadMethod = scene::class.members.find { it.name == "save" }
                loadMethod?.call(scene, fileName)
            } catch (err: Exception) {
                println(err.message)
            }

            scene.gameObjects.forEach{ gameObject ->
                try {
                    val objectLoadMethod = gameObject::class.members.find { it.name == "save" }
                    objectLoadMethod?.call(gameObject, fileName, "scene.${scene.name}")
                } catch (err: Exception) {
                    println(err.message)
                }
            }
        }
    }

    fun loadGame(fileName: String) {
        timeManager.load(fileName)
        sceneManager.gameScenes.forEach { scene ->
            val loadMethod = scene::class.members.find { it.name == "load" }
            loadMethod?.call(scene, fileName)

            scene.gameObjects.forEach{ gameObject ->
                val objectLoadMethod = gameObject::class.members.find { it.name == "load" }
                objectLoadMethod?.call(gameObject, fileName, "scene.${scene.name}")
            }
        }
    }
}