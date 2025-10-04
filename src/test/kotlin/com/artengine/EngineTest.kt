package com.artengine

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.BeforeEach

class EngineTest {
    private lateinit var engine: Engine

    @BeforeEach
    fun setUp() {
        engine = artEngine
    }

    @Test
    fun testEngineCreation() {}

    @Test
    fun testSetTargetFPS() {}
}
