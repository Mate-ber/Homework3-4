package food.decoration

data class Decoration(val ingredient: String, val something: String, val different: String) {
}

fun makeDecoration(){
    val dec1 = Decoration("Tomato")
    println(dec1)

    val dec2 = Decoration("Pineapple")
    println(dec2)

    val dec3 = Decoration("Pineapple")
    println(dec3)

    println(dec1.equals(dec2))
    println(dec2.equals(dec3))
}

fun makeDecoration() {
    val dec4 = Decoration("Tomato", "sus", "gos")

    val (ingredient1, something1, different1) = dec4
    println("Ingredient1: $ingredient1")
    println("something1: $something1")
    println("different1: $different1")
}
