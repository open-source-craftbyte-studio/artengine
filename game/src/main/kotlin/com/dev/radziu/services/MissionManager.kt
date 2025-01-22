package main.kotlin.com.dev.radziu.services
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE

@Serializable
class Mission(
    val id: String,
    val type: String,
    val text: String,
    val description: String,
    val exp: Int,
    var done: Boolean,
) {
    fun deepCopy(): Mission {
        return Mission(id, type, text, description, exp, done)
    }
}

val missionManager = MissionManager()

class MissionManager {
    val missions = mutableListOf<Mission>()

    init {
        addMission(Mission("0", "s", "Go to the roll call of the beginning of the year.", "Go to school....", 20, false))
    }

    fun addMission(mission: Mission, player: Player? = null) {
        missions.add(0, mission)
        player?.spawnSpeechBubble("New mission added to journal.")
    }

    private fun getMission(id: String): Mission? {
        return missions.find { it.id == id }
    }

    fun setMissionAsDone(id: String, player: Player? = null) {
        getMission(id)?.let { mission ->
            if (!mission.done) {
                mission.done = true
                playerStats.addExp(mission.exp)
                player?.spawnSpeechBubble("Mission accomplished.")

                missions.remove(mission)
                val firstCompletedIndex = missions.indexOfFirst { it.done }
                if (firstCompletedIndex == -1) {
                    missions.add(mission)
                } else {
                    missions.add(firstCompletedIndex, mission)
                }
            }
        }
    }

    fun save(fileName: String) {
        val json = Json.encodeToString(missions)
        saveManager.saveData(fileName, "missionManager.missions", json)
    }

    fun load(fileName: String) {
        val json = saveManager.loadData(fileName, "missionManager.missions") ?: "[]"
        missions.clear()
        missions.addAll(Json.decodeFromString(json))
    }
}

