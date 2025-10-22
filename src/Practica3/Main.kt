package Practica3

fun main() {
    val player = Player(maxStrength = 25, slotCapacity = 2)

    val sword = Sword()
    val greatsword = GreatSword()
    val bow = Bow()
    val crossbow = Crossbow()
    val arrow = Arrow()
    val bolt = Bolt()

    println("Sword usable: ${sword.canUse(player)}")
    println("Greatsword usable: ${greatsword.canUse(player)}")
    println("Bow usable: ${bow.canUse(player)}")

    player.tryAdd(arrow)

    println("Bow usable: ${bow.canUse(player)}")
    println("Crossbow usable: ${crossbow.canUse(player)}")

    player.tryAdd(bolt)
    println("Crossbow usable: ${crossbow.canUse(player)}")
}
