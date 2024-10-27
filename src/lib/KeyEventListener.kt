package com.gameEngineLib

import java.awt.event.KeyAdapter
import java.awt.event.KeyEvent
import javax.swing.JComponent

var pressedKeys: ArrayList<Int> = arrayListOf()

class KeyEventListener() : KeyAdapter() {
    override fun keyPressed(event: KeyEvent) {
        pressedKeys.add(event.keyCode)
    }

    override fun keyReleased(event: KeyEvent) {
        pressedKeys.remove(event.keyCode)
    }



    fun attachToComponent(component: JComponent) {
        component.addKeyListener(this)
        component.isFocusable = true
        component.requestFocusInWindow()
    }

    fun detachFromComponent(component: JComponent) {
        component?.removeKeyListener(this)
        component.isFocusable = false
    }

    companion object {
        fun isPressed(keyCode: Int): Boolean {
            return pressedKeys.contains(keyCode)
        }

        fun clearPressedKeys() {
            pressedKeys.clear()
        }
    }
}
