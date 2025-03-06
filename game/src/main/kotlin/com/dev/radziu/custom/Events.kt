package main.kotlin.com.dev.radziu.custom

data class PlayerGainedLevel(val newLevel: Number)
data class PlayerLearned(val lvl: Number, val text: String)
data class CloseHUD(val id: String?)
data class EndGame(val id: String?)