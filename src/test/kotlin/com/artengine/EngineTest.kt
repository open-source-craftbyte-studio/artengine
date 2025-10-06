package com.artengine

import com.artengine.types.misc.EngineState
import com.artengine.types.scene.impl.Scene
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.BeforeEach

class EngineTest {
    private lateinit var engine: Engine

    @BeforeEach
    fun setUp() {
        engine = Engine()
    }

    @Test
    fun testEngineBoot() {
        assert(engine.getState() == EngineState.STOPPED)

        engine.sceneManager.addItem(Scene("test", engine))

        Thread {
            engine.run("test")
        }.start()

        Thread.sleep(1000)
        assert(engine.getState() == EngineState.BOOTING)

        Thread.sleep(6000)
        assert(engine.getState() == EngineState.RUNNING)

        engine.stop()
        assert(engine.getState() == EngineState.STOPPED)
    }
}
