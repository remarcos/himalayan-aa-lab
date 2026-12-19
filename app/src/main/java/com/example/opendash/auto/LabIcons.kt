package com.example.opendash.auto

import com.example.opendash.auto.TripperControls.Action

internal object LabIcons {
    const val KEY = "lab-icons"
    const val SHORTCUT_PREFIX = "lab-double."
    val directions = linkedMapOf(
        Action.RIGHT to "Direita", Action.LEFT to "Esquerda",
        Action.UP to "Cima", Action.DOWN to "Baixo"
    )
    val choices = linkedMapOf(
        BikeCommand.AA_ENTER to "Confirmar",
        BikeCommand.BACK to "Voltar",
        BikeCommand.VOICE to "Assistente de voz",
        BikeCommand.AA_APPS to "Lista de aplicativos",
        BikeCommand.OPEN_MAPS to "Abrir Google Maps",
        BikeCommand.PLAY_PAUSE to "Reproduzir ou pausar",
        BikeCommand.NONE to "Desativado"
    )
    fun shortcutKey(action: Action) = SHORTCUT_PREFIX + BikeControlLayout.legacyButton(action).name
    fun shortcut(action: Action, saved: String?): BikeCommand {
        return choices.keys.firstOrNull { it.name == saved } ?: command(action, true)
    }

    const val WINDOW = 420L
    fun command(action: Action, twice: Boolean): BikeCommand = when (action) {
        Action.UP -> if (twice) BikeCommand.VOICE else BikeCommand.AA_UP
        Action.DOWN, Action.MAP_DOWN -> if (twice) BikeCommand.AA_APPS else BikeCommand.AA_DOWN
        Action.SELECT, Action.MAP_ENTER -> if (twice) BikeCommand.NONE else BikeCommand.AA_ENTER
        Action.LEFT, Action.MAP_LEFT -> if (twice) BikeCommand.BACK else BikeCommand.AA_PREVIOUS_ITEM
        Action.RIGHT, Action.MAP_RIGHT -> if (twice) BikeCommand.AA_ENTER else BikeCommand.AA_NEXT_ITEM
        else -> if (twice) BikeCommand.NONE else when (action) {
            Action.BACK -> BikeCommand.BACK
            Action.HOME -> BikeCommand.AA_HOME
            else -> BikeCommand.NONE
        }
    }
}
