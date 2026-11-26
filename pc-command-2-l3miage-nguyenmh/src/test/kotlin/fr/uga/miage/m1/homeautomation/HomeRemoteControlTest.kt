package fr.uga.miage.m1.homeautomation

import fr.uga.miage.m1.homeautomation.commands.SetThermostatTemperatureCommand
import fr.uga.miage.m1.homeautomation.commands.TurnLivingRoomLightOffCommand
import fr.uga.miage.m1.homeautomation.commands.TurnLivingRoomLightOnCommand
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class HomeRemoteControlTest {
    @Test
    fun `undo restores commands in reverse order`() {
        val home = HomeAutomationSystem()
        val remote = HomeRemoteControl()

        remote.execute(TurnLivingRoomLightOnCommand(home))
        remote.execute(SetThermostatTemperatureCommand(home, 21.5))
        remote.execute(TurnLivingRoomLightOffCommand(home))

        assertFalse(home.livingRoomLightOn)
        assertEquals(21.5, home.thermostatTemperature)
        assertTrue(remote.undo())
        assertTrue(home.livingRoomLightOn)
        assertTrue(remote.undo())
        assertEquals(20.0, home.thermostatTemperature)
        assertTrue(home.livingRoomLightOn)
    }

    @Test
    fun `undo returns false when no command has been executed`() {
        val remote = HomeRemoteControl()

        assertFalse(remote.undo())
        assertEquals(0, remote.undoCount)
    }

    @Test
    fun `failed command does not change device state or enter history`() {
        val home = HomeAutomationSystem()
        val remote = HomeRemoteControl()

        assertThrows<IllegalArgumentException> {
            remote.execute(SetThermostatTemperatureCommand(home, 35.0))
        }

        assertEquals(20.0, home.thermostatTemperature)
        assertEquals(0, remote.undoCount)
        assertFalse(remote.undo())
    }

    @Test
    fun `undo restores the prior state even when command did not change it`() {
        val home = HomeAutomationSystem(livingRoomLightOn = true)
        val remote = HomeRemoteControl()

        remote.execute(TurnLivingRoomLightOnCommand(home))
        remote.execute(TurnLivingRoomLightOffCommand(home))
        assertTrue(remote.undo())

        assertTrue(home.livingRoomLightOn)
    }
}
