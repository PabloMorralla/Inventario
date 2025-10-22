package Practica2

fun main() {
    val player = Player(maxStrength = 15)

    val key = Key(weight = 1)
    val scroll = Scroll(weight = 2)
    val treasure = Treasure(weight = 10)
    val potion = Potion(weight = 4)

    player.tryAdd(key)
    player.tryAdd(scroll)
    player.tryAdd(treasure)
    player.tryAdd(potion)
    println("Backpack: ${player.listBackpack()}")
}