package com.example.addon

import com.example.addon.module.CoordinatesHud
import com.example.addon.module.GreeterModule
import com.shindoclient.addon.api.AddonContext
import com.shindoclient.addon.api.ShindoAddon

class ExampleAddon : ShindoAddon() {

    override fun onLoad(context: AddonContext) {
        val game = context.game()

        context.register(CoordinatesHud(game))
        context.register(GreeterModule(game))

        // Type ".where" in chat
        context.registerCommand("where") {
            game.printChat("X ${game.playerX().toInt()} Y ${game.playerY().toInt()} Z ${game.playerZ().toInt()}")
        }

        context.logger().info("Example addon ready")
    }
}
