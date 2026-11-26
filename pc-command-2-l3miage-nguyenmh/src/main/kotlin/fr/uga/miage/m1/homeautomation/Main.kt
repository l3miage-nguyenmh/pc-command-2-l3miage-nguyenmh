package fr.uga.miage.m1.homeautomation

import fr.uga.miage.m1.homeautomation.commands.SetThermostatTemperatureCommand
import fr.uga.miage.m1.homeautomation.commands.TurnLivingRoomLightOffCommand
import fr.uga.miage.m1.homeautomation.commands.TurnLivingRoomLightOnCommand

fun main() {
    val home = HomeAutomationSystem()
    val remote = HomeRemoteControl()

    remote.execute(TurnLivingRoomLightOnCommand(home))
    remote.execute(SetThermostatTemperatureCommand(home, 21.5))
    remote.execute(TurnLivingRoomLightOffCommand(home))

    println("Après les commandes : lumière=${home.livingRoomLightOn}, température=${home.thermostatTemperature}°C")

    remote.undo()
    println("Après un undo : lumière=${home.livingRoomLightOn}, température=${home.thermostatTemperature}°C")

    remote.undo()
    println("Après deux undo : lumière=${home.livingRoomLightOn}, température=${home.thermostatTemperature}°C")
}
