package fr.uga.miage.m1.homeautomation.commands

import fr.uga.miage.m1.homeautomation.HomeAutomationSystem

class SetThermostatTemperatureCommand(
    private val home: HomeAutomationSystem,
    private val temperature: Double,
) : Command {
    private var previousTemperature: Double? = null

    override fun execute() {
        val oldTemperature = home.thermostatTemperature
        home.setThermostatTemperature(temperature)
        previousTemperature = oldTemperature
    }

    override fun undo() {
        val oldTemperature = checkNotNull(previousTemperature) {
            "Cannot undo a command that has not been executed."
        }
        home.setThermostatTemperature(oldTemperature)
        previousTemperature = null
    }
}
