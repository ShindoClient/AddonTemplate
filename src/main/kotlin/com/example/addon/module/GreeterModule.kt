package com.example.addon.module

import com.example.addon.listen
import com.shindoclient.addon.api.ShindoGame
import com.shindoclient.addon.api.event.ServerJoinEvent
import com.shindoclient.addon.api.event.TickEvent
import com.shindoclient.addon.api.module.Category
import com.shindoclient.addon.api.module.Module

class GreeterModule(private val game: ShindoGame) :
    Module("greeter", "Join Greeter", "Reminds you where you joined", Category.OTHER) {

    private val delay = integerSetting("delay", "Delay (seconds)", 3, 1, 10)
    private val style = modeSetting("style", "Style", "Notification", "Chat")

    private var address: String? = null
    private var ticksLeft = 0

    init {
        events().listen<ServerJoinEvent> {
            address = it.address
            ticksLeft = delay.int * 20
        }

        events().listen<TickEvent> {
            if (ticksLeft > 0 && --ticksLeft == 0) greet()
        }
    }

    override fun onDisable() {
        ticksLeft = 0
    }

    private fun greet() {
        val message = "Connected to $address"
        if (style.`is`("Chat")) game.printChat(message) else game.notify("Join Greeter", message)
    }
}
