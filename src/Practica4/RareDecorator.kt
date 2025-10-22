package Practica4

class RareDecorator (
    private val inner: IWeapon
): IWeapon, IPickable {
    override val name: String
        get() = "Rare ${inner.name}"

    override val weight: Double
        get() = inner.weight

    override val damage: Double
        get() = inner.damage * 1.15

    override val slots: Int
        get() = inner.slots
}