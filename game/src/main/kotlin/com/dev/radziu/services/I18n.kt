package main.kotlin.com.dev.radziu.services

import main.kotlin.com.dev.radziu.i18n.Lang
import main.kotlin.com.dev.radziu.i18n.eng

val i18n = I18n()

class I18n {
    var currentLanguage: Lang = eng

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