package food

abstract class MenuItem {
    abstract val name: String
}

interface Action{
    fun eat()
}

interface Calories{
    val calories: Int
}

class Pizza: MenuItem(), Action, Calories {
    override val name: String = "Pizza"
    override fun eat() {
        println("eating $name")
    }
    override val calories: Int = 1200
}

class Burger: MenuItem(), Action, Calories {
    override val name: String = "Burger"
    override fun eat() {
        println("eating $name")
    }
    override val calories: Int = 900
}

object LotOfCalories: Calories{
    override val calories: Int = 2399
}

class Salad(calories: Calories = LotOfCalories): MenuItem(), Action, Calories by LotOfCalories {
    override val name: String = "Salad"
    override fun eat() {
        println("eating $name")
    }
    fun count(){
        println("This $name contains ${calories}")
    }
}