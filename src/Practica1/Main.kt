package Practica1

fun main() {
    val player = Player(maxStrength = 20)
    val sword = Item("Sword", 10)
    val potion = Item("Potion", 3)
    val treasure = Item("Treasure", 15)

    println("Player: ${player.name}, MaxStrength: ${player.maxStrength}")
    player.tryAdd(sword)
    player.tryAdd(potion)
    player.tryAdd(treasure)
    println("Backpack: ${player.listBackpack()}")
}
