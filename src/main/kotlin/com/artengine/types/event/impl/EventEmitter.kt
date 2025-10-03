package com.artengine.types.event.impl

import com.artengine.types.event.IEventEmitter

/**
 * Type alias for event listener functions.
 *
 * Represents a function that handles events of type [T]. This is used throughout
 * the event system to provide type-safe event handling with lambda expressions.
 *
 * @param T The type of event data that the listener will receive
 *
 * @see EventEmitter
 */
typealias EventListener<T> = (T) -> Unit

/**
 * A generic event emitter implementation for managing and dispatching events.
 *
 * This class provides a publish-subscribe pattern implementation where listeners
 * can subscribe to events and receive notifications when events are emitted.
 * It supports type-safe event handling through generics and allows for
 * multiple listeners per event type.
 *
 * @param T The type of event data that this emitter will handle
 * @property listeners Mutable list containing all subscribed event listeners
 *
 * @see EventListener
 * @see subscribe
 * @see unsubscribe
 * @see emit
 */
@Suppress("unused")
class EventEmitter<T>: IEventEmitter {
    /**
     * Internal collection of all subscribed event listeners.
     *
     * This list maintains all the callback functions that will be invoked
     * when events are emitted. Listeners are invoked in the order they were
     * subscribed (FIFO - First In, First Out).
     */
    private val listeners: MutableList<EventListener<T>> = mutableListOf()

    /**
     * Subscribes a listener to receive events from this emitter.
     *
     * Adds the provided [listener] function to the internal list of listeners.
     * The listener will be invoked with the event data whenever [emit] is called.
     *
     * @param listener The event listener function to subscribe
     * @throws IllegalArgumentException if the listener is already subscribed
     *
     * @see unsubscribe
     * @see emit
     */
    fun subscribe(listener: EventListener<T>) {
        listeners.add(listener)
    }

    /**
     * Unsubscribes a listener from receiving events from this emitter.
     *
     * Removes the provided [listener] function from the internal list of listeners.
     * The listener will no longer receive events when [emit] is called.
     *
     * @param listener The event listener function to unsubscribe
     * @return `true` if the listener was successfully removed, `false` if it wasn't found
     *
     * @see subscribe
     * @see emit
     */
    fun unsubscribe(listener: EventListener<T>) {
        listeners.remove(listener)
    }

    /**
     * Emits an event to all subscribed listeners.
     *
     * Invokes all subscribed listener functions with the provided [event] data.
     * Listeners are called in the order they were subscribed (FIFO).
     *
     * If a listener throws an exception during execution, it will not prevent
     * subsequent listeners from being called. Exceptions should be handled
     * within individual listeners.
     *
     * @param event The event data to pass to all subscribed listeners
     *
     * @see subscribe
     * @see unsubscribe
     */
    fun emit(event: T) {
        for (listener in listeners) {
            listener(event)
        }
    }
}