package fr.uga.miage.m1.homeautomation

class HomeAutomationSystem(
    livingRoomLightOn: Boolean = false,
    initialThermostatTemperature: Double = 20.0,
) {
    var livingRoomLightOn: Boolean = livingRoomLightOn
        private set

    var thermostatTemperature: Double = initialThermostatTemperature
        private set

    init {
        setThermostatTemperature(initialThermostatTemperature)
    }

    fun setLivingRoomLight(on: Boolean) {
        livingRoomLightOn = on
    }

    fun setThermostatTemperature(temperature: Double) {
        require(temperature.isFinite() && temperature in MIN_TEMPERATURE..MAX_TEMPERATURE) {
            "Temperature must be between $MIN_TEMPERATURE and $MAX_TEMPERATURE °C."
        }
        thermostatTemperature = temperature
    }

    companion object {
        const val MIN_TEMPERATURE = 5.0
        const val MAX_TEMPERATURE = 30.0
    }
}
