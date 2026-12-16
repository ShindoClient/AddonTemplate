package com.example.addon

import com.shindoclient.addon.api.event.AddonEvent
import com.shindoclient.addon.api.event.EventBus
import com.shindoclient.addon.api.event.Subscription

/** Kotlin shorthand: events().listen<TickEvent> { ... } */
inline fun <reified E : AddonEvent> EventBus.listen(noinline handler: (E) -> Unit): Subscription =
    on(E::class.java) { handler(it) }
