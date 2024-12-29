package main.kotlin.com.dev.radziu.services
import kotlinx.serialization.Serializable
import main.kotlin.com.dev.radziu.objects.Player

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
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "f", "xyz", "x", 20, false))
        addMission(Mission("0", "s", "Go to the roll call of the beginning of the year.", "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.", 20, false))
    }

    fun addMission(mission: Mission, player: Player? = null) {
        missions.add(0, mission)
        player?.spawnSpeechBubble("New mission added to journal.")
    }

    fun getMission(id: String): Mission? {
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
}

