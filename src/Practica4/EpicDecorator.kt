package Practica4

class EpicDecorator (
    val inner: IWeapon
): IWeapon, IPickable {
    override val name: String
        get() = "Epic ${inner.name}"

    override val weight: Double
        get() = inner.weight

    override val damage: Double
        get() = inner.damage * 1.3

    override val slots: Int
        get() = inner.slots
}