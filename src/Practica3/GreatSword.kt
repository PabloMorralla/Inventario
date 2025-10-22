package Practica3

class GreatSword: Weapon(), IUsable, IPickable {
    override val name: String = "Great Sword"
    override val weight: Int = 7
    override val damage: Int = 7
    override val slots: Int = 2

    override fun canUse(player: Player): Boolean {
        return true
    }
}
