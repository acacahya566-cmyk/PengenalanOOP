
class initOrder(name: String) {
    val firstProperty = "Firs property : $name".also(::println)

    init {
        println("First Initializer block that prints ${name}")
    }

    val secondProperty = "Secon property: ${name.length}".also(::println)

    init {
        println("Secon Initializer blok that print ${name.length}")
    }
}
fun main(){
    val initOrder= initOrder("RPL")
}