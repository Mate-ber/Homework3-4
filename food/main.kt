package food

class Food{
    companion object{
        var food: String = "Pizza"
        fun giveMenu(food: String) = println("We only make $food!")
    }
}

fun companionObject(){
    println(Food.food)
    Food.giveMenu("Burger")
}

fun pairsAndTriples(){
    val ingredient = "Tomato" to "Salad"
    println("We use ${ingredient.first} to make ${ingredient.second}")

    val menu = Triple("Pizza", "Burger", "Salad")
    println("There is one bad food in menu: ${menu.toString()}")
    println("There is one bad food in menu: ${menu.toList()}")
    println("There is one bad food in menu: ${menu.toList().toArray()}")

    val moreIngredient = ("Tomato" to "Cucumber") to "Salad"
    println("We use both ${moreIngredient.first.first} and ${moreIngredient.first.second} to make ${moreIngredient.second}")

    val (menuElement1, menuElement2, menuElement3) = menu
    println("There is one bad food in menu: ${menuElement1}, ${menuElement2}, ${menuElement3}")
}

fun collections(){
    val priceOfFood = listOf(4, 10, 15, 20)

    println("Whole menu will cost you ${priceOfFood.sum()}")
    println("There are ${priceOfFood.size} things in menu")
    println("Here are prices shuffled ${priceOfFood.shuffled()}")

    print("If you still have not see the prices here you go: ")
    for (price in priceOfFood.listIterator()){
        print("$price ")
    }
    println()

    val foodWithPrice = hashMapOf("Pizza" to 20, "Burger" to 15, "Khinkali" to 10, "Salad" to 4)

    println("Pizza costs: ${foodWithPrice.get("Pizza")}")
    println("Random food? Hmm, ${if(foodWithPrice.get("Banana") == null) "we don't have" else "Oh, we have everything"} ")
    println("Random food price? ${foodWithPrice.getOrElse("Banana"){"actually we don't have it"}}")
}

const val food = "Pizza"

object FoodPrices {
    const val pizzaPrice = 20
    const val burgerPrice = 15
    const val saladPrice = 4
}

class RestaurantMenu {
    companion object {
        const val bestFood = "Pizza"
        const val worstFood = "Salad"
    }
}

fun constants(){
    val prices = Triple(FoodPrices.pizzaPrice, FoodPrices.burgerPrice, FoodPrices.saladPrice)
    println("Food prices are ${prices.toList()}")
}

open class foodItem(val name: String, private val calories: Int)

class healthyFood(calories: Int) : foodItem("Salad", calories)

fun healthyFood.print() = println("Healthy Food")

val foodItem.isHealthy: Boolean
    get() = name == "Salad"

fun extensionFunctions(){
    fun String.hasSpaces() = indexOf(" ") != -1

    fun foodItem.isPizza() = name == "Pizza"

    fun foodItem?.eat() {
        this?.apply {
            println("You ate $name. Yum!")
        }
    }

    val food = "Baked Pizza"
    println("Does $food have spaces? ${food.hasSpaces()}")

    val salad = healthyFood(calories = 100)
    val item: foodItem = salad

    println("Is it pizza? ${salad.isPizza()}")
    println("Is it healthy? ${item.isHealthy}")

    salad.print()
    item.eat()
}

fun homeWork3(){
    companionObject()
    pairsAndTriples()
    collections()
    constants()
    extensionFunctions()
}

fun buildMenu1(){
    val myMenu = Menu()

    myMenu.printMenu()
    myMenu.thirdPage = "Changed food"
    myMenu.printMenu()
}

fun buildMenu2(){
    val myMenu1 = Menu()
    myMenu1.printMenu()

    val myMenu2 = Menu(firstPage = "Khinkali")
    myMenu2.printMenu()

    val myMenu3 = Menu(thirdPage = "Khinkali", firstPage = "Xaxvi", secondPage = "Xixo")
    myMenu3.printMenu()
}

fun buildMenu3(){
    val myMenu1 = Menu(foodCount = 3)
    myMenu1.printMenu()
}

fun buildSmallMenu(){
    val myMenu1 = Menu()
    myMenu1.printMenu()

    println()

    val myMenu2 = smallMenu("Khinkali")
    myMenu2.printMenu()
}

fun buildMenuItem(){
    val pizza = Pizza()
    val burger = Burger()

    println(pizza.name)
    pizza.eat()

    println(burger.name)
    burger.eat()
}

fun buildSalad(){
    val salad = Salad()
    salad.eat()
    println(salad.name)
    println(salad.calories)
    salad.count()
}

fun homeWork4(){
    buildMenu1()
    buildMenu2()
    buildMenu3()
    buildSmallMenu()
    buildMenuItem()
    buildSalad()
}

fun main(){
     homeWork3()
    homeWork4()
}