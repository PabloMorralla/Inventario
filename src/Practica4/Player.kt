package Practica4

class Player (
    var name: String = "Aranthor",
    var maxStrength: Int = 10,
    var backpack: MutableList<IPickable> = mutableListOf<IPickable>(),
    var slotCapacity: Int = 2
) {
    fun currentLoad(): Double {
        var totalLoad: Double = 0.0
        for (i in backpack) totalLoad += i.weight
        return totalLoad
    }

    fun canAdd(item: IPickable): Boolean {
        return (currentLoad() + item.weight <= maxStrength)
    }

    //Returns true if the item was added; false if not
    fun tryAdd(item: IPickable): Boolean {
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
        for (i in 0..<backpack.size)
            string += backpack[i].name + if (i == backpack.size-1) "." else ", "
        return string
    }
}