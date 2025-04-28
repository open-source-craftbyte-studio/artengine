package main.kotlin.com.dev.radziu.i18n

val fill_line = " ".repeat(100)
val fill_and_space = fill_line + "\n" + fill_line

open class Lang {
    val translations: MutableMap<String, Any> = mutableMapOf()
}