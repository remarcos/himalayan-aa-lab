package com.example.opendash.auto

import com.example.opendash.auto.TripperControls.Action

internal object LabIcons {
    const val KEY = "lab-icons"
    const val WINDOW = 420L
    fun command(action: Action, twice: Boolean): BikeCommand = when (action) {
        Action.UP -> if (twice) BikeCommand.VOICE else BikeCommand.AA_UP
        Action.DOWN, Action.MAP_DOWN -> if (twice) BikeCommand.AA_APPS else BikeCommand.AA_DOWN
        Action.SELECT, Action.MAP_ENTER -> if (twice) BikeCommand.BACK else BikeCommand.AA_ENTER
        else -> if (twice) BikeCommand.NONE else when (action) {
            Action.LEFT, Action.MAP_LEFT -> BikeCommand.AA_PREVIOUS_ITEM
            Action.RIGHT, Action.MAP_RIGHT -> BikeCommand.AA_NEXT_ITEM
            Action.BACK -> BikeCommand.BACK
            Action.HOME -> BikeCommand.AA_HOME
            else -> BikeCommand.NONE
        }
    }
}
