package Practica4

interface IWeapon: IPickable {
    override val name: String
    override val weight: Double
    val damage: Double
    val slots: Int
}