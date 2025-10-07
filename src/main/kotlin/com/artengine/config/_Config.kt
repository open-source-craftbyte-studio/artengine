package com.artengine.config

import java.awt.Font

val config = Config()

class Config {
    val engineName = "ArtEngine"

    val logoPath = "/images/icon.png"
    val chanPath = "/images/chan.png"

    var fontPath = "/fonts/PS2P.ttf"
    var fontStyle = Font.PLAIN

    var loadingText = "Loading..."

    val defaultFps = 144L

    val boot = Boot()
}