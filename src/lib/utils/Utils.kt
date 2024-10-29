package lib.utils

import java.io.File

interface Utils {
    fun path(relativePath: String): String {
        val packagePath = this::class.java.`package`.name.replace('.', '/')
        return File("./src/$packagePath/$relativePath").absolutePath
    }
}