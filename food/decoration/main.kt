package food.decoration

fun dataClass(){
    makeDecoration()
}

enum class Some(val desctiption: Int){
    Bad(1000), Good(1000), Something(1000);
}

fun enumSingleton(){
    println(Some.Bad.name)
    println(Some.Bad.ordinal)
    println(Some.Bad.desctiption)
}

fun main(){
    dataClass()
    enumSingleton()
}