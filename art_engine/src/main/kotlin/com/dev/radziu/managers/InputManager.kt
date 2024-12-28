package com.dev.radziu.managers

import java.awt.event.KeyEvent
import java.awt.event.KeyListener
import java.awt.event.MouseEvent
import java.awt.event.MouseListener
import java.awt.event.MouseMotionListener
import java.awt.event.MouseWheelEvent
import java.awt.event.MouseWheelListener
import javax.swing.JComponent

val inputManager = InputManager()

@Suppress("unused")
class InputManager : MouseListener, KeyListener, MouseMotionListener, MouseWheelListener {
    private val pressedKeys = mutableSetOf<Int>()
    private val justPressedKeys = mutableSetOf<Int>()
    private val justReleasedKeys = mutableSetOf<Int>()

    private val pressedMouseButtons = mutableSetOf<Int>()
    private val justPressedMouseButtons = mutableSetOf<Int>()
    private val justReleasedMouseButtons = mutableSetOf<Int>()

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

@Suppress("unused", "ConstPropertyName", "SpellCheckingInspection")
object KEY {
    const val _MOUSE_BUTTON_1: Int = 1
    const val _MOUSE_BUTTON_2: Int = 2
    const val _MOUSE_BUTTON_3: Int = 3

    const val _ENTER: Int = '\n'.code
    const val _BACK_SPACE: Int = '\b'.code
    const val _TAB: Int = '\t'.code
    const val _CANCEL: Int = 0x03
    const val _CLEAR: Int = 0x0C
    const val _SHIFT: Int = 0x10
    const val _CONTROL: Int = 0x11
    const val _ALT: Int = 0x12
    const val _PAUSE: Int = 0x13
    const val _CAPS_LOCK: Int = 0x14
    const val _ESCAPE: Int = 0x1B
    const val _SPACE: Int = 0x20
    const val _PAGE_UP: Int = 0x21
    const val _PAGE_DOWN: Int = 0x22
    const val _END: Int = 0x23
    const val _HOME: Int = 0x24
    const val _LEFT: Int = 0x25
    const val _UP: Int = 0x26
    const val _RIGHT: Int = 0x27
    const val _DOWN: Int = 0x28
    const val _COMMA: Int = 0x2C
    const val _MINUS: Int = 0x2D
    const val _PERIOD: Int = 0x2E
    const val _SLASH: Int = 0x2F
    const val _0: Int = 0x30
    const val _1: Int = 0x31
    const val _2: Int = 0x32
    const val _3: Int = 0x33
    const val _4: Int = 0x34
    const val _5: Int = 0x35
    const val _6: Int = 0x36
    const val _7: Int = 0x37
    const val _8: Int = 0x38
    const val _9: Int = 0x39
    const val _SEMICOLON: Int = 0x3B
    const val _EQUALS: Int = 0x3D
    const val _A: Int = 0x41
    const val _B: Int = 0x42
    const val _C: Int = 0x43
    const val _D: Int = 0x44
    const val _E: Int = 0x45
    const val _F: Int = 0x46
    const val _G: Int = 0x47
    const val _H: Int = 0x48
    const val _I: Int = 0x49
    const val _J: Int = 0x4A
    const val _K: Int = 0x4B
    const val _L: Int = 0x4C
    const val _M: Int = 0x4D
    const val _N: Int = 0x4E
    const val _O: Int = 0x4F
    const val _P: Int = 0x50
    const val _Q: Int = 0x51
    const val _R: Int = 0x52
    const val _S: Int = 0x53
    const val _T: Int = 0x54
    const val _U: Int = 0x55
    const val _V: Int = 0x56
    const val _W: Int = 0x57
    const val _X: Int = 0x58
    const val _Y: Int = 0x59
    const val _Z: Int = 0x5A
    const val _OPEN_BRACKET: Int = 0x5B
    const val _BACK_SLASH: Int = 0x5C
    const val _CLOSE_BRACKET: Int = 0x5D
    const val _NUMPAD0: Int = 0x60
    const val _NUMPAD1: Int = 0x61
    const val _NUMPAD2: Int = 0x62
    const val _NUMPAD3: Int = 0x63
    const val _NUMPAD4: Int = 0x64
    const val _NUMPAD5: Int = 0x65
    const val _NUMPAD6: Int = 0x66
    const val _NUMPAD7: Int = 0x67
    const val _NUMPAD8: Int = 0x68
    const val _NUMPAD9: Int = 0x69
    const val _MULTIPLY: Int = 0x6A
    const val _ADD: Int = 0x6B
    const val _SEPARATOR: Int = 0x6C
    const val _SUBTRACT: Int = 0x6D
    const val _DECIMAL: Int = 0x6E
    const val _DIVIDE: Int = 0x6F
    const val _DELETE: Int = 0x7F /* ASCII DEL */
    const val _NUM_LOCK: Int = 0x90
    const val _SCROLL_LOCK: Int = 0x91
    const val _F1: Int = 0x70
    const val _F2: Int = 0x71
    const val _F3: Int = 0x72
    const val _F4: Int = 0x73
    const val _F5: Int = 0x74
    const val _F6: Int = 0x75
    const val _F7: Int = 0x76
    const val _F8: Int = 0x77
    const val _F9: Int = 0x78
    const val _F10: Int = 0x79
    const val _F11: Int = 0x7A
    const val _F12: Int = 0x7B
    const val _F13: Int = 0xF000
    const val _F14: Int = 0xF001
    const val _F15: Int = 0xF002
    const val _F16: Int = 0xF003
    const val _F17: Int = 0xF004
    const val _F18: Int = 0xF005
    const val _F19: Int = 0xF006
    const val _F20: Int = 0xF007
    const val _F21: Int = 0xF008
    const val _F22: Int = 0xF009
    const val _F23: Int = 0xF00A
    const val _F24: Int = 0xF00B
    const val _PRINTSCREEN: Int = 0x9A
    const val _INSERT: Int = 0x9B
    const val _HELP: Int = 0x9C
    const val _META: Int = 0x9D
    const val _BACK_QUOTE: Int = 0xC0
    const val _QUOTE: Int = 0xDE
    const val _KP_UP: Int = 0xE0
    const val _KP_DOWN: Int = 0xE1
    const val _KP_LEFT: Int = 0xE2
    const val _KP_RIGHT: Int = 0xE3
    const val _DEAD_GRAVE: Int = 0x80
    const val _DEAD_ACUTE: Int = 0x81
    const val _DEAD_CIRCUMFLEX: Int = 0x82
    const val _DEAD_TILDE: Int = 0x83
    const val _DEAD_MACRON: Int = 0x84
    const val _DEAD_BREVE: Int = 0x85
    const val _DEAD_ABOVEDOT: Int = 0x86
    const val _DEAD_DIAERESIS: Int = 0x87
    const val _DEAD_ABOVERING: Int = 0x88
    const val _DEAD_DOUBLEACUTE: Int = 0x89
    const val _DEAD_CARON: Int = 0x8a
    const val _DEAD_CEDILLA: Int = 0x8b
    const val _DEAD_OGONEK: Int = 0x8c
    const val _DEAD_IOTA: Int = 0x8d
    const val _DEAD_VOICED_SOUND: Int = 0x8e
    const val _DEAD_SEMIVOICED_SOUND: Int = 0x8f
    const val _AMPERSAND: Int = 0x96
    const val _ASTERISK: Int = 0x97
    const val _QUOTEDBL: Int = 0x98
    const val _LESS: Int = 0x99
    const val _GREATER: Int = 0xa0
    const val _BRACELEFT: Int = 0xa1
    const val _BRACERIGHT: Int = 0xa2
    const val _AT: Int = 0x0200
    const val _COLON: Int = 0x0201
    const val _CIRCUMFLEX: Int = 0x0202
    const val _DOLLAR: Int = 0x0203
    const val _EURO_SIGN: Int = 0x0204
    const val _EXCLAMATION_MARK: Int = 0x0205
    const val _INVERTED_EXCLAMATION_MARK: Int = 0x0206
    const val _LEFT_PARENTHESIS: Int = 0x0207
    const val _NUMBER_SIGN: Int = 0x0208
    const val _PLUS: Int = 0x0209
    const val _RIGHT_PARENTHESIS: Int = 0x020A
    const val _UNDERSCORE: Int = 0x020B
    const val _WINDOWS: Int = 0x020C
    const val _CONTEXT_MENU: Int = 0x020D
    const val _FINAL: Int = 0x0018
    const val _CONVERT: Int = 0x001C
    const val _NONCONVERT: Int = 0x001D
    const val _ACCEPT: Int = 0x001E
    const val _MODECHANGE: Int = 0x001F
    const val _KANA: Int = 0x0015
    const val _KANJI: Int = 0x0019
    const val _ALPHANUMERIC: Int = 0x00F0
    const val _KATAKANA: Int = 0x00F1
    const val _HIRAGANA: Int = 0x00F2
    const val _FULL_WIDTH: Int = 0x00F3
    const val _HALF_WIDTH: Int = 0x00F4
    const val _ROMAN_CHARACTERS: Int = 0x00F5
    const val _ALL_CANDIDATES: Int = 0x0100
    const val _PREVIOUS_CANDIDATE: Int = 0x0101
    const val _CODE_INPUT: Int = 0x0102
    const val _JAPANESE_KATAKANA: Int = 0x0103
    const val _JAPANESE_HIRAGANA: Int = 0x0104
    const val _JAPANESE_ROMAN: Int = 0x0105
    const val _KANA_LOCK: Int = 0x0106
    const val _INPUT_METHOD_ON_OFF: Int = 0x0107
    const val _CUT: Int = 0xFFD1
    const val _COPY: Int = 0xFFCD
    const val _PASTE: Int = 0xFFCF
    const val _UNDO: Int = 0xFFCB
    const val _AGAIN: Int = 0xFFC9
    const val _FIND: Int = 0xFFD0
    const val _PROPS: Int = 0xFFCA
    const val _STOP: Int = 0xFFC8
    const val _COMPOSE: Int = 0xFF20
    const val _ALT_GRAPH: Int = 0xFF7E
    const val _BEGIN: Int = 0xFF58
    const val _UNDEFINED: Int = 0x0
}