package Practica4

class BasicBow: IWeapon, IPickable {
    override val name: String = "Bow"
    override val weight: Double = 3.0
    override val damage: Double = 2.0
    override val slots: Int = 2
}
