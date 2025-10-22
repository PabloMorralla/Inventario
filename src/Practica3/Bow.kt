package Practica3

class Bow: Weapon(), IUsable, IPickable {
    override val name: String = "Bow"
    override val weight: Int = 2
    override val damage: Int = 5
    override val slots: Int = 2

    override fun canUse(player: Player): Boolean {
        return ( player.backpack.find{it.name == "Arrow"} != null )
    }
}
