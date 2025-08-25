package com.artengine.managers

import com.artengine.types.EventEmitter
import com.artengine.types.EventListener

val eventManager = EventManager()

@Suppress("unused")
class EventManager {
    private val emitters: MutableMap<Class<*>, EventEmitter<*>> = mutableMapOf()

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> getEmitter(eventType: Class<T>): EventEmitter<T> {
        return emitters.computeIfAbsent(eventType) { EventEmitter<T>() } as EventEmitter<T>
    }

    fun <T : Any> emit(event: T) {
        val emitter = getEmitter(event::class.java) as EventEmitter<T>
        emitter.emit(event)
    }

    fun <T : Any> subscribe(eventType: Class<T>, listener: EventListener<T>) {
        getEmitter(eventType).subscribe(listener)
    }

    fun <T : Any> unsubscribe(eventType: Class<T>, listener: EventListener<T>) {
        getEmitter(eventType).unsubscribe(listener)
    }
}