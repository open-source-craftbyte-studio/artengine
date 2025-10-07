package com.artengine.config

import java.awt.Font

val config = Config()

class Config {
    val engineName = "ArtEngine"

    val logoPath = "/images/icon.png"
    val chanPath = "/images/chan.png"

    val fontPath = "/fonts/PS2P.ttf"
    val fontStyle = Font.PLAIN

    val defaultFps = 144L

    val boot = Boot()
}