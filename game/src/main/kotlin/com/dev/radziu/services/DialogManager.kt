package main.kotlin.com.dev.radziu.services

import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.Anastazja
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.ZabkaEmployee

var dialogManager = DialogManager()

class DialogManager {
    val usedDialogs: MutableSet<String> = mutableSetOf()
    private val dialogs: Map<String, (Array<Any?>) -> Unit> = mapOf(
        MONSTER_MISSION to { args -> monsterMission(args[0] as ZabkaEmployee, args[1] as Player) },
        ANASTAZJA_MISSION_1 to { args -> anastazjaMission1(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_MISSION_2 to { args -> anastazjaMission2(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_MISSION_3 to { args -> anastazjaMission3(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_MISSION_4 to { args -> anastazjaMission4(args[0] as Anastazja, args[1] as Player) },
    )

    fun startDialog(id: String, args: Array<Any?>) {
        if (usedDialogs.contains(id)) return
        // TODO close opened UI
        usedDialogs.add(id)

        val dialog = dialogs[id]
        if (dialog != null) {
            Thread {
                args.forEach { arg ->
                    if (arg is Player) {
                        arg.freezeLoop = true
                    }
                }

                dialog(args)

                args.forEach { arg ->
                    if (arg is Player) {
                        arg.freezeLoop = false
                    }
                }
            }.start()
        }
    }

    private fun handleDialog(dialogs: List<Pair<GameObject, String>>) {
        var currentSpeaker: GameObject? = null

        dialogs.forEach { (speaker, line) ->
            if (currentSpeaker != null && currentSpeaker != speaker) {
                currentSpeaker.let {
                    it::class.members.find { it.name == "stopSpeak" }?.call(it)
                    Thread.sleep(500)
                }
            }

            currentSpeaker = speaker
            speaker::class.members.find { it.name == "speak" }?.let { speakMethod ->
                speakMethod.call(speaker, i18n.T(line))
                Thread.sleep(4000)
            }
        }

        currentSpeaker?.let {
            it::class.members.find { it.name == "stopSpeak" }?.call(it)
            Thread.sleep(500)
        }
        Thread.sleep(500)
    }

    private fun monsterMission(frogMan: ZabkaEmployee, player: Player) {
        handleDialog(
            listOf(
                frogMan to "dialog.0.0",
                frogMan to "dialog.0.1",
                player to "dialog.0.2"
            )
        )

        missionManager.addMission(mission1, player)
    }

    private fun anastazjaMission1(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                anastazja to "dialog.1.0",
                player to "dialog.1.1",
                anastazja to "dialog.1.2",
                anastazja to "dialog.1.3",
                anastazja to "dialog.1.4",
                player to "dialog.1.5",
                anastazja to "dialog.1.6",
                player to "dialog.1.7"
            )
        )

        missionManager.addMission(mission2, player)
    }

    private fun anastazjaMission2(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.2.0",
                anastazja to "dialog.2.1",
                anastazja to "dialog.2.2",
                player to "dialog.2.3",
            )
        )

        missionManager.setMissionAsDone("2", player)
        missionManager.addMission(mission3, player)
    }

    private fun anastazjaMission3(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.3.0",
                anastazja to "dialog.3.1",
                anastazja to "dialog.3.2",
                anastazja to "dialog.3.3",
                player to "dialog.3.4",
                anastazja to "dialog.3.5",
                player to "dialog.3.6",
            )
        )

        missionManager.setMissionAsDone("3", player)
        missionManager.addMission(mission4, player)
    }

    private fun anastazjaMission4(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.4.0",
                anastazja to "dialog.4.1",
                anastazja to "dialog.4.2",
                anastazja to "dialog.4.3",
                player to "dialog.4.4",
            )
        )

        missionManager.setMissionAsDone("4", player)
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "dialogManager.used", usedDialogs.joinToString(","))
    }

    fun load(fileName: String) {
        val loadedData = saveManager.loadData(fileName, "dialogManager.used") ?: ""
        usedDialogs.clear()
        usedDialogs.addAll(loadedData.split(",").filter { it.isNotEmpty() })
    }
}

const val MONSTER_MISSION = "monsterMission"
const val ANASTAZJA_MISSION_1 = "anastazjaMission1"
const val ANASTAZJA_MISSION_2 = "anastazjaMission2"
const val ANASTAZJA_MISSION_3 = "anastazjaMission3"
const val ANASTAZJA_MISSION_4 = "anastazjaMission4"

// todo
const val ALEX_MISSION_1 = "alexMission1"
const val DORIAN_MISSION_1 = "dorianMission1"