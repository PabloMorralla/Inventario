package Practica4

class SteelDecorator (
    private val inner: IWeapon
): IWeapon, IPickable {
    override val name: String
        get() = "Steel ${inner.name}"

    override val weight: Double
        get() = inner.weight * 0.9

    override val damage: Double
        get() = inner.damage * 1.1

    override val slots: Int
        get() = inner.slots
}