package main.kotlin.com.dev.radziu.services
import com.dev.radziu.managers.eventManager
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import main.kotlin.com.dev.radziu.custom.PopupMessage
import main.kotlin.com.dev.radziu.objects.Player

const val SCHOOL_TYPE = "s"
const val FRIEND_TYPE = "f"
const val FROG_TYPE = "z"

val mission0 = Mission("0", SCHOOL_TYPE, "mission.0.title", "mission.0.desc", 20, false)
val mission1 = Mission("1", FRIEND_TYPE, "mission.1.title", "mission.1.desc", 500, false)
val mission2 = Mission("2", FRIEND_TYPE, "mission.2.title", "mission.2.desc", 500, false)
val mission3 = Mission("3", FRIEND_TYPE, "mission.3.title", "mission.3.desc", 500, false)
val mission4 = Mission("4", FRIEND_TYPE, "mission.4.title", "mission.4.desc", 500, false)
val mission5 = Mission("5", FRIEND_TYPE, "mission.5.title", "mission.5.desc", 500, false)
val mission6 = Mission("6", FRIEND_TYPE, "mission.6.title", "mission.6.desc", 500, false)
val mission7 = Mission("7", FRIEND_TYPE, "mission.7.title", "mission.7.desc", 500, false)
val mission8 = Mission("8", FRIEND_TYPE, "mission.8.title", "mission.8.desc", 500, false)
val mission9 = Mission("9", FRIEND_TYPE, "mission.9.title", "mission.9.desc", 500, false)
val mission10 = Mission("10", FROG_TYPE, "mission.10.title", "mission.10.desc", 100, false)
val mission11 = Mission("11", SCHOOL_TYPE, "mission.11.title", "mission.11.desc", 100, false)
val mission12 = Mission("12", SCHOOL_TYPE, "mission.12.title", "mission.12.desc", 100, false)
val mission13 = Mission("13", SCHOOL_TYPE, "mission.13.title", "mission.13.desc", 100, false)
val mission14 = Mission("14", SCHOOL_TYPE, "mission.14.title", "mission.14.desc", 100, false)
val mission15 = Mission("15", SCHOOL_TYPE, "mission.15.title", "mission.15.desc", 100, false)
val mission16 = Mission("16", SCHOOL_TYPE, "mission.16.title", "mission.16.desc", 100, false)
val mission17 = Mission("17", SCHOOL_TYPE, "mission.17.title", "mission.17.desc", 100, false)
val mission18 = Mission("18", SCHOOL_TYPE, "mission.18.title", "mission.18.desc", 100, false)
val mission19 = Mission("19", SCHOOL_TYPE, "mission.19.title", "mission.19.desc", 100, false)
val mission20 = Mission("20", SCHOOL_TYPE, "mission.20.title", "mission.20.desc", 100, false)
val mission21 = Mission("21", SCHOOL_TYPE, "mission.21.title", "mission.21.desc", 100, false)
val mission22 = Mission("22", SCHOOL_TYPE, "mission.22.title", "mission.22.desc", 100, false)
val mission23 = Mission("23", SCHOOL_TYPE, "mission.23.title", "mission.23.desc", 100, false)

var missionManager = MissionManager()

class MissionManager {
    val missions = mutableListOf<Mission>()

    init {
        addMission(mission0)
    }

    fun addMission(mission: Mission) {
        missions.add(0, mission)
        eventManager.emit(PopupMessage(i18n.T("mission.new")))
    }

    fun getMission(id: String): Mission? {
        return missions.find { it.id == id }
    }

    fun setMissionAsDone(id: String) {
        getMission(id)?.let { mission ->
            if (!mission.done) {
                mission.done = true
                playerStats.addExp(mission.exp)
                eventManager.emit(PopupMessage(i18n.T("mission.done")))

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