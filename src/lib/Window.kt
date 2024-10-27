package com.gameEngineLib

import java.awt.event.WindowEvent
import javax.swing.JFrame


class GameWindow() : JFrame() {
    var refreshRate: Long = 60
    var windowWidth: Int = 800
    var windowHeight: Int = 600

    fun runWindow() {
        this.setSize(windowWidth, windowHeight)
        this.defaultCloseOperation = EXIT_ON_CLOSE
        this.isVisible = true
        this.add(gameCanvas)
        this.isResizable = false
        this.pack()
    }

    fun refresh() {
        gameCanvas?.repaint()
        Thread.sleep(1000L / refreshRate)
    }
}