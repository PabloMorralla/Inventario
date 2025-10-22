package Practica3

class Sword: Weapon(), IUsable, IPickable {
    override val name: String = "Sword"
    override val weight: Int = 5
    override val damage: Int = 5
    override val slots: Int = 1

    override fun canUse(player: Player): Boolean {
        return true
    }
}
