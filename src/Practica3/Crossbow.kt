package Practica3

class Crossbow: Weapon(), IUsable, IPickable {
    override val name: String = "Crossbow"
    override val weight: Int = 5
    override val damage: Int = 7
    override val slots: Int = 3

    override fun canUse(player: Player): Boolean {
        return ( player.backpack.find{it.name == "Bolt"} != null )
    }
}
