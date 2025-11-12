package food

open class Menu(open var firstPage: String = "Pizza", var secondPage: String = "Burger", var thirdPage: String = "Salad") {

    open var foodNames: String
        get() = "$firstPage, $secondPage, $thirdPage"
        set(changer: String) { firstPage = changer}

    init{
        println("We now have a Menu")
    }

    init{
        println("Menu items start with $firstPage")
    }

    constructor(foodCount: Int) : this(){
        val menuPages = foodCount
        thirdPage = "We have menu size which is ${menuPages}"
    }

    open fun printMenu() {
        println("On first page we have: $firstPage, on second page we have: $secondPage, on third page: $thirdPage and so on...")
        println(foodNames)
    }
}

class smallMenu (override var firstPage: String): Menu(firstPage = firstPage, secondPage = "Empty", thirdPage = "Empty") {
    override var foodNames: String
        get() = "$firstPage"
        set(changer: String) { firstPage = changer}
}
