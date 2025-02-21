package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.sceneManager
import main.kotlin.com.dev.radziu.i18n.Lang
import main.kotlin.com.dev.radziu.i18n.eng

val i18n = I18n()

class I18n {
    var currentLanguage: Lang = eng

    fun changeLanguage(lang: Lang) {
        currentLanguage = lang

        sceneManager.gameScenes.forEach { scene ->
            val loadMethod = scene::class.members.find { it.name == "reloadLang" }
            loadMethod?.call(scene)

            scene.gameObjects.forEach{ gameObject ->
                val objectLoadMethod = gameObject::class.members.find { it.name == "reloadLang" }
                objectLoadMethod?.call(gameObject)
            }
        }
    }

    fun T(key: String): String {
        val parts = key.split(".")
        var current: Any? = currentLanguage.translations

        for (part in parts) {
            current = (current as? Map<*, *>)?.get(part)
            if (current == null) {
                return key
            }
        }

        return current as? String ?: key
    }
}