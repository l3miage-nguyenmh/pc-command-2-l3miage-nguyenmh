package fr.uga.miage.m1.homeautomation

import fr.uga.miage.m1.homeautomation.commands.Command

class HomeRemoteControl {
    private val history = mutableListOf<Command>()

    val undoCount: Int
        get() = history.size

    fun execute(command: Command) {
        command.execute()
        history.add(command)
    }

    fun undo(): Boolean {
        val command = history.lastOrNull() ?: return false
        command.undo()
        history.removeAt(history.lastIndex)
        return true
    }
}
