package com.example.addon.module

import com.shindoclient.addon.api.ShindoGame
import com.shindoclient.addon.api.hud.HudCanvas
import com.shindoclient.addon.api.module.HudModule

class CoordinatesHud(private val game: ShindoGame) : HudModule("coordinates", "Addon Coordinates", "Shows your position") {

    private val showHeight = booleanSetting("show_height", "Show height", true)
    private val accent = colorSetting("accent", "Label color", 0xFF55FFFF.toInt())

    override fun render(canvas: HudCanvas, partialTicks: Float) {
        if (!game.isInWorld && !canvas.isEditing) return

        val y = if (showHeight.get()) " / ${game.playerY().toInt()}" else ""
        val value = "${game.playerX().toInt()}$y / ${game.playerZ().toInt()}"

        val labelWidth = canvas.textWidth("XYZ ", 9f)
        val width = labelWidth + canvas.textWidth(value, 9f) + 12f

        canvas.background(width, 18f)
        canvas.text("XYZ ", 6f, 5.5f, 9f, accent.get())
        canvas.text(value, 6f + labelWidth, 5.5f, 9f)
        canvas.size(width.toInt(), 18)
    }
}
