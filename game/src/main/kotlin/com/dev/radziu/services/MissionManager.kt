package main.kotlin.com.dev.radziu.services
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import main.kotlin.com.dev.radziu.objects.Player

const val SCHOOL_TYPE = "s"
const val FRIEND_TYPE = "f"
const val FROG_TYPE = "z"

val mission0 = Mission("0", SCHOOL_TYPE, i18n.T("mission.0.title"), i18n.T("mission.0.desc"), 20, false)
val mission1 = Mission("1", FRIEND_TYPE, i18n.T("mission.1.title"), i18n.T("mission.1.desc"), 500, false)
val mission2 = Mission("2", FRIEND_TYPE, i18n.T("mission.2.title"), i18n.T("mission.2.desc"), 500, false)
val mission3 = Mission("3", FRIEND_TYPE, i18n.T("mission.3.title"), i18n.T("mission.3.desc"), 500, false)
val mission4 = Mission("4", FRIEND_TYPE, i18n.T("mission.4.title"), i18n.T("mission.4.desc"), 500, false)
val mission5 = Mission("5", FRIEND_TYPE, i18n.T("mission.5.title"), i18n.T("mission.5.desc"), 500, false)
val mission6 = Mission("6", FRIEND_TYPE, i18n.T("mission.6.title"), i18n.T("mission.6.desc"), 500, false)
val mission7 = Mission("7", FRIEND_TYPE, i18n.T("mission.7.title"), i18n.T("mission.7.desc"), 500, false)
val mission8 = Mission("8", FRIEND_TYPE, i18n.T("mission.8.title"), i18n.T("mission.8.desc"), 500, false)
val mission9 = Mission("9", FRIEND_TYPE, i18n.T("mission.9.title"), i18n.T("mission.9.desc"), 500, false)
val mission10 = Mission("10", FROG_TYPE, i18n.T("mission.10.title"), i18n.T("mission.10.desc"), 100, false)

var missionManager = MissionManager()

class MissionManager {
    val missions = mutableListOf<Mission>()

    init {
        addMission(mission0)
    }

    fun addMission(mission: Mission, player: Player? = null) {
        missions.add(0, mission)
        player?.spawnSpeechBubble(i18n.T("mission.new"))
    }

    fun getMission(id: String): Mission? {
        return missions.find { it.id == id }
    }

    fun setMissionAsDone(id: String, player: Player? = null) {
        getMission(id)?.let { mission ->
            if (!mission.done) {
                mission.done = true
                playerStats.addExp(mission.exp)
                player?.spawnSpeechBubble(i18n.T("mission.done"))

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