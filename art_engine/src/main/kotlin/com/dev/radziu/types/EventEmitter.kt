package com.dev.radziu.types

typealias EventListener<T> = (T) -> Unit

@Suppress("unused")
class EventEmitter<T> {
    private val listeners: MutableList<EventListener<T>> = mutableListOf()
    fun subscribe(listener: EventListener<T>) {
        listeners.add(listener)
    }

    fun unsubscribe(listener: EventListener<T>) {
        listeners.remove(listener)
    }

    fun emit(event: T) {
        for (listener in listeners) {
            listener(event)
        }
    }
}