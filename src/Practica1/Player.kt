package Practica1

class Player (
    var name: String = "Aranthor",
    var maxStrength: Int = 10,
    var backpack: MutableList<Item> = mutableListOf<Item>()
) {
    fun currentLoad(): Int {
        var totalLoad: Int = 0
        for (i in backpack) totalLoad += i.weight
        return totalLoad
    }

    fun canAdd(item: Item): Boolean {
        return (currentLoad() + item.weight <= maxStrength)
    }

    //Returns true if the item was added; false if not
    fun tryAdd(item: Item): Boolean {
        if (canAdd(item)) {
            backpack.add(item)
            println("Added ${item.name} (+${item.weight}). Current load: ${currentLoad()}/$maxStrength")
            return true
        }
        else {
            println("Cannot add ${item.name} (+${item.weight}). Exceeds by ${currentLoad() + item.weight - maxStrength} (${currentLoad()}/$maxStrength)")
            return false
        }
    }

    fun listBackpack(): String{
        var string = ""
        for (i in 0..backpack.size-1)
            string += backpack[i].name + if (i == backpack.size-1) "." else ", "
        return string
    }
}