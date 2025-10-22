package Practica4

class BasicSword: IWeapon, IPickable {
    override val name: String = "Sword"
    override val weight: Double = 5.0
    override val damage: Double = 3.0
    override val slots: Int = 2
}