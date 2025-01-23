package main.kotlin.com.dev.radziu.services

import main.kotlin.com.dev.radziu.objects.Player
import main.kotlin.com.dev.radziu.objects.ZabkaEmployee

var dialogManager = DialogManager()

const val MONSTER_MISSION = "monsterMission"

class DialogManager {
    val usedDialogs: MutableSet<String> = mutableSetOf()
    private val dialogs: Map<String, (Array<Any?>) -> Unit> = mapOf(
        MONSTER_MISSION to { args -> monsterMission(args[0] as ZabkaEmployee, args[1] as Player) },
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

    private fun monsterMission(frogMan: ZabkaEmployee, player: Player) {
        frogMan.speak("You know that we had a supply of Monsters.")
        Thread.sleep(4000)
        frogMan.speak("Drinking such a Monster makes you renew some of your energy.")
        Thread.sleep(4000)
        frogMan.stopSpeak()
        Thread.sleep(500)

        player.speak("I have to try.")
        Thread.sleep(4000)
        player.stopSpeak()
        Thread.sleep(500)

        missionManager.addMission(Mission("2", "z", "Buy and drink one monster in Żabka.", "", 100, false), player)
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