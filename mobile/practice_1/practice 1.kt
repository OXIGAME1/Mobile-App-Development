// Задание 11. Интерфейсы Shape + Named

interface Shape {

    fun area(): Double

    // Метод по умолчанию: переопределять не обязательно
    fun describe(): String = "Фигура: ${area()}"
}

interface Named {
    val name: String
}

class Circle(val radius: Double) : Shape, Named {
    override val name: String = "Круг"

    override fun area(): Double = Math.PI * radius * radius
}

fun main() {
    val circle = Circle(2.0)
    println("name = ${circle.name}")
    println("area = ${"%.2f".format(circle.area())}")
    println("describe = ${circle.describe()}")
}