package Practica4

class MithrilDecorator(
    val inner: IWeapon
): IWeapon, IPickable {
    override val name: String
        get() = "Mithril ${inner.name}"

    override val weight: Double
        get() = inner.weight * 0.75

    override val damage: Double
        get() = inner.damage * 1.2

    override val slots: Int
        get() = inner.slots
}