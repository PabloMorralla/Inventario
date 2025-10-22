package Practica3

abstract class Weapon: IPickable, IUsable {
    abstract override val name: String
    abstract override val weight: Int
    abstract val damage: Int
    abstract val slots: Int

    abstract override fun canUse(player: Player): Boolean
}
