package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.CloseHUD
import main.kotlin.com.dev.radziu.custom.EndGame
import main.kotlin.com.dev.radziu.custom.PlayerGainedLevel
import main.kotlin.com.dev.radziu.objects.Alex
import main.kotlin.com.dev.radziu.objects.Anastazja
import main.kotlin.com.dev.radziu.objects.Dorian
import main.kotlin.com.dev.radziu.objects.Hobo
import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.Rector
import main.kotlin.com.dev.radziu.objects.ZabkaEmployee
import main.kotlin.com.dev.radziu.ui.HUD.HUD

var dialogManager = DialogManager()

class DialogManager {
    val usedDialogs: MutableSet<String> = mutableSetOf()
    private val dialogs: Map<String, (Array<Any?>) -> Unit> = mapOf(
        MONSTER_MISSION to { args -> monsterMission(args[0] as ZabkaEmployee, args[1] as Player) },
        ANASTAZJA_DIALOG_1 to { args -> anastazjaDialog1(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_DIALOG_2 to { args -> anastazjaDialog2(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_DIALOG_3 to { args -> anastazjaDialog3(args[0] as Anastazja, args[1] as Player) },
        ANASTAZJA_DIALOG_4 to { args -> anastazjaDialog4(args[0] as Anastazja, args[1] as Player) },
        DORIAN_DIALOG_1 to { args -> dorianDialog1(args[0] as Dorian, args[1] as Player)},
        DORIAN_DIALOG_2 to { args -> dorianDialog2(args[0] as Dorian, args[1] as Player)},
        DORIAN_DIALOG_3 to { args -> dorianDialog3(args[0] as Dorian, args[1] as Player)},
        DORIAN_DIALOG_4 to { args -> dorianDialog4(args[0] as Dorian, args[1] as Player)},
        ALEX_DIALOG_1 to { args -> alexDialog1(args[0] as Alex, args[1] as Player)},
        ALEX_DIALOG_2 to { args -> alexDialog2(args[0] as Alex, args[1] as Player)},
        ALEX_DIALOG_3 to { args -> alexDialog3(args[0] as Alex, args[1] as Player)},
        ALEX_DIALOG_4 to { args -> alexDialog4(args[0] as Alex, args[1] as Player)},
        RECTOR_DIALOG_1 to { args -> rectorDialog1(args[0] as Rector, args[1] as Player)},
        RECTOR_DIALOG_2 to { args -> rectorDialog2(args[0] as Rector, args[1] as Player)},
        HOBO_DIALOG_1 to { args -> dialogHobo1(args[0] as Hobo, args[1] as Player)},
        HOBO_DIALOG_2 to { args -> dialogHobo2(args[0] as Hobo, args[1] as Player)},
        HOBO_DIALOG_3 to { args -> dialogHobo3(args[0] as Hobo, args[1] as Player)},
        HOBO_DIALOG_4 to { args -> dialogHobo4(args[0] as Hobo, args[1] as Player)},
    )

    fun startDialog(id: String, args: Array<Any?>) {
        if (usedDialogs.contains(id)) return
        eventManager.emit(CloseHUD("HUD"))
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

        missionManager.addMission(mission10, player)
    }

    private fun anastazjaDialog1(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                anastazja to "dialog.anastazja_1.0",
                player to "dialog.anastazja_1.1",
                anastazja to "dialog.anastazja_1.2",
                anastazja to "dialog.anastazja_1.3",
                anastazja to "dialog.anastazja_1.4",
                anastazja to "dialog.anastazja_1.5",
                player to "dialog.anastazja_1.6",
                anastazja to "dialog.anastazja_1.7",
                anastazja to "dialog.anastazja_1.8",
                player to "dialog.anastazja_1.9",
                anastazja to "dialog.anastazja_1.10",
                anastazja to "dialog.anastazja_1.11",
                anastazja to "dialog.anastazja_1.12",
                player to "dialog.anastazja_1.13",
                player to "dialog.anastazja_1.14",
                anastazja to "dialog.anastazja_1.15",
                anastazja to "dialog.anastazja_1.16",
                anastazja to "dialog.anastazja_1.17",
                player to "dialog.anastazja_1.18",
            )
        )

        missionManager.addMission(mission1, player)
    }

    private fun anastazjaDialog2(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.anastazja_2.0",
                anastazja to "dialog.anastazja_2.1",
                anastazja to "dialog.anastazja_2.2",
                anastazja to "dialog.anastazja_2.3",
                anastazja to "dialog.anastazja_2.4",
                player to "dialog.anastazja_2.5",
                anastazja to "dialog.anastazja_2.6",
                anastazja to "dialog.anastazja_2.7",
                player to "dialog.anastazja_2.8",
                anastazja to "dialog.anastazja_2.9",
                anastazja to "dialog.anastazja_2.10",
                anastazja to "dialog.anastazja_2.11",
                anastazja to "dialog.anastazja_2.12",
                player to "dialog.anastazja_2.13",
            )
        )

        missionManager.setMissionAsDone("1", player)
        missionManager.addMission(mission2, player)
    }

    private fun anastazjaDialog3(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.anastazja_3.0",
                player to "dialog.anastazja_3.1",
                anastazja to "dialog.anastazja_3.2",
                anastazja to "dialog.anastazja_3.3",
                player to "dialog.anastazja_3.4",
                anastazja to "dialog.anastazja_3.5",
                anastazja to "dialog.anastazja_3.6",
                anastazja to "dialog.anastazja_3.7",
                player to "dialog.anastazja_3.8",
            )
        )

        missionManager.setMissionAsDone("2", player)
        missionManager.addMission(mission3, player)
    }

    private fun anastazjaDialog4(anastazja: Anastazja, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.anastazja_3.0",
                anastazja to "dialog.anastazja_3.1",
                anastazja to "dialog.anastazja_3.2",
                anastazja to "dialog.anastazja_3.3",
            )
        )

        missionManager.setMissionAsDone("3", player)
    }

    private fun dorianDialog1(dorian: Dorian, player: Player) {
        handleDialog(
            listOf(
                dorian to "dialog.dorian_1.0",
                player to "dialog.dorian_1.1",
                dorian to "dialog.dorian_1.2",
                player to "dialog.dorian_1.3",
                dorian to "dialog.dorian_1.4",
                player to "dialog.dorian_1.5",
                dorian to "dialog.dorian_1.6",
                dorian to "dialog.dorian_1.7",
                player to "dialog.dorian_1.8",
            )
        )

        missionManager.addMission(mission4, player)
    }

    private fun dorianDialog2(dorian: Dorian, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.dorian_2.0",
                dorian to "dialog.dorian_2.1",
                player to "dialog.dorian_2.2",
                dorian to "dialog.dorian_2.3",
                player to "dialog.dorian_2.4",
                dorian to "dialog.dorian_2.5",
                player to "dialog.dorian_2.6",
                dorian to "dialog.dorian_2.7",
                player to "dialog.dorian_2.8",
            )
        )

        missionManager.setMissionAsDone("4", player)
        missionManager.addMission(mission5, player)
    }

    private fun dorianDialog3(dorian: Dorian, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.dorian_3.0",
                dorian to "dialog.dorian_3.1",
                player to "dialog.dorian_3.2",
                dorian to "dialog.dorian_3.3",
                player to "dialog.dorian_3.4",
                dorian to "dialog.dorian_3.5",
                player to "dialog.dorian_3.6",
                dorian to "dialog.dorian_3.7",
                player to "dialog.dorian_3.8",
                dorian to "dialog.dorian_3.9",
                player to "dialog.dorian_3.10",
                dorian to "dialog.dorian_3.11",
                player to "dialog.dorian_3.12",
                dorian to "dialog.dorian_3.13",
                player to "dialog.dorian_3.14",
            )
        )

        missionManager.setMissionAsDone("5", player)
        missionManager.addMission(mission6, player)
    }

    private fun dorianDialog4(dorian: Dorian, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.dorian_4.0",
                dorian to "dialog.dorian_4.1",
                dorian to "dialog.dorian_4.2",
                player to "dialog.dorian_4.3",
                dorian to "dialog.dorian_4.4",
                player to "dialog.dorian_4.5",
                dorian to "dialog.dorian_4.6",
                player to "dialog.dorian_4.7",
                dorian to "dialog.dorian_4.8",
            )
        )

        missionManager.setMissionAsDone("6", player)
    }

    private fun alexDialog1(alex: Alex, player: Player) {
        handleDialog(
            listOf(
                alex to "dialog.alex_1.0",
                player to "dialog.alex_1.1",
                alex to "dialog.alex_1.2",
                player to "dialog.alex_1.3",
                alex to "dialog.alex_1.4",
                player to "dialog.alex_1.5",
                alex to "dialog.alex_1.6",
                player to "dialog.alex_1.7",
                alex to "dialog.alex_1.8",
                alex to "dialog.alex_1.9",
                player to "dialog.alex_1.10",
            )
        )

        missionManager.addMission(mission7, player)
    }

    private fun alexDialog2(alex: Alex, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.alex_2.0",
                alex to "dialog.alex_2.1",
                player to "dialog.alex_2.2",
                alex to "dialog.alex_2.3",
                player to "dialog.alex_2.4",
                alex to "dialog.alex_2.5",
                player to "dialog.alex_2.6",
                alex to "dialog.alex_2.7",
                player to "dialog.alex_2.8",
                alex to "dialog.alex_2.9",
                player to "dialog.alex_2.10",
            )
        )

        missionManager.setMissionAsDone("7", player)
        missionManager.addMission(mission8, player)
    }

    private fun alexDialog3(alex: Alex, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.alex_3.0",
                alex to "dialog.alex_3.1",
                player to "dialog.alex_3.2",
                alex to "dialog.alex_3.3",
                player to "dialog.alex_3.4",
                alex to "dialog.alex_3.5",
                player to "dialog.alex_3.6",
                alex to "dialog.alex_3.7",
                player to "dialog.alex_3.8",
                alex to "dialog.alex_3.9",
                player to "dialog.alex_3.10",
            )
        )

        missionManager.setMissionAsDone("8", player)
        missionManager.addMission(mission9, player)
    }

    private fun alexDialog4(alex: Alex, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.alex_4.0",
                alex to "dialog.alex_4.1",
                player to "dialog.alex_4.2",
                alex to "dialog.alex_4.3",
                player to "dialog.alex_4.4",
                alex to "dialog.alex_4.5",
                player to "dialog.alex_4.6",
                alex to "dialog.alex_4.7",
                player to "dialog.alex_4.8",
            )
        )

        missionManager.setMissionAsDone("9", player)
    }

    fun dialogHobo1(hobo: Hobo, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.hobo_1.0",
                hobo to "dialog.hobo_1.1",
                player to "dialog.hobo_1.2",
                hobo to "dialog.hobo_1.3",
                player to "dialog.hobo_1.4",
                hobo to "dialog.hobo_1.5",
            )
        )

        missionManager.addMission(mission21, player)
    }

    fun dialogHobo2(hobo: Hobo, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.hobo_2.0",
                hobo to "dialog.hobo_2.1",
                player to "dialog.hobo_2.2",
                hobo to "dialog.hobo_2.3",
                player to "dialog.hobo_2.4",
                hobo to "dialog.hobo_2.5",
            )
        )

        missionManager.setMissionAsDone("21", player)
        missionManager.addMission(mission22, player)
    }


    fun dialogHobo3(hobo: Hobo, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.hobo_3.0",
                hobo to "dialog.hobo_3.1",
                player to "dialog.hobo_3.2",
                hobo to "dialog.hobo_3.3",
                player to "dialog.hobo_3.4",
                hobo to "dialog.hobo_3.5",
            )
        )

        missionManager.setMissionAsDone("22", player)
        missionManager.addMission(mission23, player)
    }

    fun dialogHobo4(hobo: Hobo, player: Player) {
        handleDialog(
            listOf(
                player to "dialog.hobo_4.0",
                hobo to "dialog.hobo_4.1",
                player to "dialog.hobo_4.2",
                hobo to "dialog.hobo_4.3",
                player to "dialog.hobo_4.4",
            )
        )

        missionManager.setMissionAsDone("23", player)
    }


    private fun rectorDialog1(rector: Rector, player: Player) {
        handleDialog(
            listOf(
                rector to "dialog.rector_1.0",
                rector to "dialog.rector_1.1",
                rector to "dialog.rector_1.2",
                rector to "dialog.rector_1.3",
                rector to "dialog.rector_1.4",
                rector to "dialog.rector_1.5",
                rector to "dialog.rector_1.6",
                rector to "dialog.rector_1.7",
                rector to "dialog.rector_1.8",
                rector to "dialog.rector_1.9",
                rector to "dialog.rector_1.10",
                rector to "dialog.rector_1.11",
                rector to "dialog.rector_1.12",
                rector to "dialog.rector_1.13",
            )
        )

        missionManager.setMissionAsDone("0", player)
        missionManager.addMission(mission20, player)
        missionManager.addMission(mission11, player)
        missionManager.addMission(mission12, player)
        missionManager.addMission(mission13, player)
    }

    private fun rectorDialog2(rector: Rector, player: Player) {
        handleDialog(
            listOf(
                rector to "dialog.rector_2.0",
                rector to "dialog.rector_2.1",
                rector to "dialog.rector_2.2",
                rector to "dialog.rector_2.3",
                rector to "dialog.rector_2.4",
                rector to "dialog.rector_2.5",
                rector to "dialog.rector_2.6",
                rector to "dialog.rector_2.7",
                rector to "dialog.rector_2.8",
                rector to "dialog.rector_2.9",
            )
        )

        missionManager.setMissionAsDone("20", player)
        eventManager.emit(EndGame("HUD"))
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

const val ANASTAZJA_DIALOG_1 = "anastazjaDialog1"
const val ANASTAZJA_DIALOG_2 = "anastazjaDialog2"
const val ANASTAZJA_DIALOG_3 = "anastazjaDialog3"
const val ANASTAZJA_DIALOG_4 = "anastazjaDialog4"

const val ALEX_DIALOG_1 = "alexDialog1"
const val ALEX_DIALOG_2 = "alexDialog2"
const val ALEX_DIALOG_3 = "alexDialog3"
const val ALEX_DIALOG_4 = "alexDialog4"

const val DORIAN_DIALOG_1 = "dorianDialog1"
const val DORIAN_DIALOG_2 = "dorianDialog2"
const val DORIAN_DIALOG_3 = "dorianDialog3"
const val DORIAN_DIALOG_4 = "dorianDialog4"

const val RECTOR_DIALOG_1 = "rectorDialog1"
const val RECTOR_DIALOG_2 = "rectorDialog2"

const val HOBO_DIALOG_1 = "hoboDialog1"
const val HOBO_DIALOG_2 = "hoboDialog2"
const val HOBO_DIALOG_3 = "hoboDialog3"
const val HOBO_DIALOG_4 = "hoboDialog4"