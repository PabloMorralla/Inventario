package Practica4

fun main(){
    val player = Player()

    val epicMithrilSword = EpicDecorator(MithrilDecorator(BasicSword()))
    println("Created weapon: ${epicMithrilSword.name}")
    println("Weight: ${epicMithrilSword.weight}")
    println("Damage: ${epicMithrilSword.damage}")
    player.tryAdd(epicMithrilSword)

    println()

    val rareSteelBow = RareDecorator(SteelDecorator(BasicBow()))
    println("Created weapon: ${rareSteelBow.name}")
    println("Weight: ${rareSteelBow.weight}")
    println("Damage: ${rareSteelBow.damage}")
    player.tryAdd(rareSteelBow)
}
