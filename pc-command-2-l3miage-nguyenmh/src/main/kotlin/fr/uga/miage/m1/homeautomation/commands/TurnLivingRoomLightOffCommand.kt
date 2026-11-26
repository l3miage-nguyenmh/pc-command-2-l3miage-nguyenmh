package fr.uga.miage.m1.homeautomation.commands

import fr.uga.miage.m1.homeautomation.HomeAutomationSystem

class TurnLivingRoomLightOffCommand(
    private val home: HomeAutomationSystem,
) : Command {
    private var previousState: Boolean? = null

    override fun execute() {
        previousState = home.livingRoomLightOn
        home.setLivingRoomLight(false)
    }

    override fun undo() {
        val state = checkNotNull(previousState) { "Cannot undo a command that has not been executed." }
        home.setLivingRoomLight(state)
        previousState = null
    }
}
