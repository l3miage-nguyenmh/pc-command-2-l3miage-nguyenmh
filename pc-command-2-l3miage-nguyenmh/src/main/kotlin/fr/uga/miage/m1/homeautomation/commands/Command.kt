package fr.uga.miage.m1.homeautomation.commands

interface Command {
    fun execute()

    fun undo()
}
