package com.artengine.types.input

import java.awt.event.KeyEvent
import java.awt.event.KeyListener
import java.awt.event.MouseEvent
import java.awt.event.MouseListener
import java.awt.event.MouseMotionListener
import java.awt.event.MouseWheelEvent
import java.awt.event.MouseWheelListener
import javax.swing.JComponent

@Suppress("unused")
class InputManager : MouseListener, KeyListener, MouseMotionListener, MouseWheelListener {
    val pressedKeys = mutableSetOf<Int>()
    val justPressedKeys = mutableSetOf<Int>()
    val justReleasedKeys = mutableSetOf<Int>()

    val pressedMouseButtons = mutableSetOf<Int>()
    val justPressedMouseButtons = mutableSetOf<Int>()
    val justReleasedMouseButtons = mutableSetOf<Int>()

    var mouseX: Int = 0
        private set
    var mouseY: Int = 0
        private set
    var scrollDirection: Int = 0
        private set

    override fun keyPressed(event: KeyEvent) {
        if(pressedKeys.add(event.keyCode)) {
            justPressedKeys.add(event.keyCode)
        }
    }

    override fun keyReleased(event: KeyEvent) {
        if (pressedKeys.remove(event.keyCode)) {
            justReleasedKeys.add(event.keyCode)
        }
    }

    override fun mousePressed(event: MouseEvent) {
        if (pressedMouseButtons.add(event.button)) {
            justPressedMouseButtons.add(event.button)
        }
    }

    override fun mouseReleased(event: MouseEvent) {
        if (pressedMouseButtons.remove(event.button)) {
            justReleasedMouseButtons.add(event.button)
        }
    }

    override fun mouseMoved(event: MouseEvent) {
        mouseX = event.x
        mouseY = event.y
    }

    override fun mouseDragged(event: MouseEvent) {
        mouseX = event.x
        mouseY = event.y
    }

    override fun mouseWheelMoved(event: MouseWheelEvent) {
        scrollDirection = when {
            event.wheelRotation < 0 -> -1
            event.wheelRotation > 0 -> 1
            else -> 0
        }
    }

    fun isScrollingUp(): Boolean {
        return scrollDirection == -1
    }

    fun isScrollingDown(): Boolean {
        return scrollDirection == 1
    }

    fun isMousePressed(button: Int): Boolean {
        return pressedMouseButtons.contains(button)
    }

    fun onMousePress(button: Int): Boolean {
        return justPressedMouseButtons.remove(button)
    }

    fun onMouseRelease(button: Int): Boolean {
        return justReleasedMouseButtons.remove(button)
    }

    fun isPressed(keyCode: Int): Boolean {
        return pressedKeys.contains(keyCode)
    }

    fun onPress(keyCode: Int): Boolean {
        return justPressedKeys.contains(keyCode)
    }

    fun onRelease(keyCode: Int): Boolean {
        return justReleasedKeys.contains(keyCode)
    }

    fun attachToComponent(component: JComponent) {
        component.addKeyListener(this)
        component.addMouseListener(this)
        component.addMouseMotionListener(this)
        component.addMouseWheelListener(this)
        component.isFocusable = true
        component.requestFocusInWindow()
    }

    fun detachFromComponent(component: JComponent) {
        component.removeKeyListener(this)
        component.removeMouseListener(this)
        component.removeMouseMotionListener(this)
        component.removeMouseWheelListener(this)
        component.isFocusable = false
    }

    fun clearShortEvents() {
        justPressedKeys.clear()
        justReleasedKeys.clear()
        justPressedMouseButtons.clear()
        justReleasedMouseButtons.clear()
        scrollDirection = 0
    }

    // not needed functions from interface
    override fun mouseClicked(event: MouseEvent) {}
    override fun mouseEntered(event: MouseEvent) {}
    override fun mouseExited(event: MouseEvent) {}
    override fun keyTyped(event: KeyEvent) {}
}

