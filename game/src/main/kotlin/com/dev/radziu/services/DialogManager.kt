package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.eventManager
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.CloseHUD
import main.kotlin.com.dev.radziu.custom.EndGame
import main.kotlin.com.dev.radziu.objects.kids.Alex
import main.kotlin.com.dev.radziu.objects.kids.Anastazja
import main.kotlin.com.dev.radziu.objects.kids.Dorian
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.objects.teachers.Rector
import main.kotlin.com.dev.radziu.objects.peoples.Employee
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import kotlin.reflect.jvm.isAccessible

var dialogManager = DialogManager()

class DialogManager {
    var isDialogOn = false
    val usedDialogs: MutableSet<String> = mutableSetOf()
    private val dialogs: Map<String, (Array<Any?>) -> Unit> = mapOf(
        MONSTER_MISSION to { args -> monsterMission(args[0] as Employee, args[1] as Player) },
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
    )

    fun areAllDone(dialogs: Array<String>): Boolean = dialogs.all { it in usedDialogs }

    fun startDialog(id: String, args: Array<Any?>) {
        if (usedDialogs.contains(id)) return
        eventManager.emit(CloseHUD(HUD_NAME))
        usedDialogs.add(id)

        val dialog = dialogs[id]
        if (dialog != null) {
            Thread {
                isDialogOn = true
                dialog(args)
                isDialogOn = false
            }.start()
        }
    }

    fun waitOrSkip(timeoutMs: Long, skipKey: Int): Boolean {
        var elapsed = 0L
        val interval = 50L
        var skipped = false

        while (elapsed < timeoutMs) {
            if (!skipped && inputManager.isPressed(skipKey)) {
                skipped = true
                break
            }
            Thread.sleep(interval)
            elapsed += interval
        }

        while (inputManager.isPressed(skipKey)) {
            Thread.sleep(10)
        }

        return skipped
    }

    fun callStopSpeakOrModule(target: Any) {
        val direct = target::class.members
            .firstOrNull { it.name == "stopSpeak" }
            ?.apply { isAccessible = true }

        if (direct != null) {
            direct.call(target)
            return
        }

        val speakModule = target::class.members
            .firstOrNull { it.name == "speakModule" }
            ?.apply { isAccessible = true }
            ?.call(target)

        speakModule?.let {
            it::class.members
                .firstOrNull { m -> m.name == "stopSpeak" }
                ?.apply { isAccessible = true }
                ?.call(it)
        }
    }

    fun callSpeakOrModule(target: Any, text: String) {
        val direct = target::class.members
            .firstOrNull { it.name == "speak" }
            ?.apply { isAccessible = true }

        if (direct != null) {
            direct.call(target, text)
            return
        }

        val speakModule = target::class.members
            .firstOrNull { it.name == "speakModule" }
            ?.apply { isAccessible = true }
            ?.call(target)

        speakModule?.let {
            it::class.members
                .firstOrNull { m -> m.name == "speak" }
                ?.apply { isAccessible = true }
                ?.call(it, text)
        }
    }

    private fun handleDialog(dialogs: List<Pair<GameObject, String>>) {
        var currentSpeaker: GameObject? = null

        dialogs.forEach { (speaker, line) ->
            if (currentSpeaker != null) {
                callStopSpeakOrModule(currentSpeaker)
                if (currentSpeaker != speaker) {
                    waitOrSkip(500, input.skip)
                }
            }

            currentSpeaker = speaker
            callSpeakOrModule(speaker, i18n.t(line))
            waitOrSkip(4000, input.skip)
        }

        waitOrSkip(500, input.skip)
        if (currentSpeaker != null) {
            callStopSpeakOrModule(currentSpeaker)
        }
    }

    private fun monsterMission(frogMan: Employee, player: Player) {
        handleDialog(
            listOf(
                frogMan to "dialog.0.0",
                frogMan to "dialog.0.1",
                player to "dialog.0.2"
            )
        )

        missionManager.addMission(mission10)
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

        missionManager.addMission(mission1)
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

        missionManager.setMissionAsDone("1")
        playerStats.skillTree.graphicsLvl++
        missionManager.addMission(mission2)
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

        missionManager.setMissionAsDone("2")
        playerStats.skillTree.graphicsLvl++
        missionManager.addMission(mission3)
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
        playerStats.skillTree.graphicsLvl++
        missionManager.setMissionAsDone("3")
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

        missionManager.addMission(mission4)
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

        missionManager.setMissionAsDone("4")
        playerStats.skillTree.programmingLvl++
        missionManager.addMission(mission5)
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

        missionManager.setMissionAsDone("5")
        playerStats.skillTree.programmingLvl++
        missionManager.addMission(mission6)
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

        playerStats.skillTree.programmingLvl++
        missionManager.setMissionAsDone("6")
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

        missionManager.addMission(mission7)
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

        missionManager.setMissionAsDone("7")
        playerStats.skillTree.gameDesignLvl++
        missionManager.addMission(mission8)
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

        missionManager.setMissionAsDone("8")
        playerStats.skillTree.gameDesignLvl++
        missionManager.addMission(mission9)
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

        playerStats.skillTree.gameDesignLvl++
        missionManager.setMissionAsDone("9")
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

        missionManager.setMissionAsDone("0")
        missionManager.addMission(mission20)
        missionManager.addMission(mission11)
        missionManager.addMission(mission12)
        missionManager.addMission(mission13)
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

        missionManager.setMissionAsDone("20")
        eventManager.emit(EndGame(HUD_NAME))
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