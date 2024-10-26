package com.gameEngineLib

import java.time.Duration
import javax.swing.*

class GameWindow() : JFrame() {
    public val canvas = GameCanvas()
    public var refreshRate: Long = 60
    public var windowWidth: Int = 800
    public var windowHeight: Int = 600

    fun runWindow() {
        this.setSize(windowWidth, windowHeight)
        this.defaultCloseOperation = EXIT_ON_CLOSE
        this.isVisible = true
        this.add(canvas)
        this.isResizable = false
        this.pack()
    }

    fun refresh() {
        canvas.repaint()
        Thread.sleep(1000L / refreshRate)
    }
}