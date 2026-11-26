package fr.uga.miage.m1.homeautomation.commands

import fr.uga.miage.m1.homeautomation.HomeAutomationSystem
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class HomeCommandsTest {
    @Test
    fun `light commands execute and undo`() {
        val home = HomeAutomationSystem()
        val turnOn = TurnLivingRoomLightOnCommand(home)
        val turnOff = TurnLivingRoomLightOffCommand(home)

        turnOn.execute()
        assertTrue(home.livingRoomLightOn)
        turnOn.undo()
        assertFalse(home.livingRoomLightOn)

        turnOn.execute()
        turnOff.execute()
        assertFalse(home.livingRoomLightOn)
        turnOff.undo()
        assertTrue(home.livingRoomLightOn)
    }

    @Test
    fun `temperature command restores its previous value`() {
        val home = HomeAutomationSystem()
        val command = SetThermostatTemperatureCommand(home, 22.0)

        command.execute()
        assertEquals(22.0, home.thermostatTemperature)
        command.undo()
        assertEquals(20.0, home.thermostatTemperature)
    }

    @Test
    fun `temperature outside allowed range is rejected`() {
        val home = HomeAutomationSystem()

        assertThrows<IllegalArgumentException> {
            home.setThermostatTemperature(4.0)
        }
        assertThrows<IllegalArgumentException> {
            home.setThermostatTemperature(Double.NaN)
        }
        assertEquals(20.0, home.thermostatTemperature)
    }

    @Test
    fun `command cannot be undone before execution`() {
        val command = TurnLivingRoomLightOnCommand(HomeAutomationSystem())

        assertThrows<IllegalStateException> { command.undo() }
    }
}
