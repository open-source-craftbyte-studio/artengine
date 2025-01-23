package main.kotlin.com.dev.radziu.services

import main.kotlin.com.dev.radziu.scenes.CITY_SCENE

var gameManager = GameManager()

class GameManager {
    var currentScene = CITY_SCENE

    fun save(fileName: String) {
        saveManager.saveData(fileName, "gameManager.currentScene", currentScene)
    }

    fun load(fileName: String) {
        currentScene = saveManager.loadData(fileName, "gameManager.currentScene") ?: CITY_SCENE
    }
}