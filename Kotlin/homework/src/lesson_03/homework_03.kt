package lesson_03

open class Animal(val name: String) {
    open val description: String = "Животное"

    open fun sound() {
        print("Звук животного")
    }
}

class Dog(name: String) : Animal(name) {
    override val description: String = "Собака"

    override fun sound() {
        print("Гав")
    }

}

class Cat(name: String) : Animal(name) {
    override val description: String = "Кот"

    override fun sound() {
        print("Мяу!!1!")
    }
}

// Пример:
// Circle: area=12.57, perim=12.57
// Square: area=9.00, perim=12.00

abstract class Shape {

    abstract fun area(): Double
    abstract fun perimeter(): Double
    fun info(): String = "${this::class.simpleName}: area=%.2f, perim=%.2f".format(area(), perimeter())
}

class Circle(val radius: Double) : Shape() {
    override fun area(): Double{
        return Math.PI * radius * radius
    }
    override fun perimeter(): Double{
        return 2.0 * radius * Math.PI
    }
}

class Square(val side: Double) : Shape() {
    override fun area(): Double{
        return side * side
    }
    override fun perimeter(): Double{
        return side + side + side + side
    }
}

class Triangle(val a: Double, val b: Double, val c: Double) : Shape() {
    private val p : Double = (a + b + c) / 2.0
    override fun area(): Double{
        return Math.sqrt(p * (p - a) * (p - b) * (p - c)) // формула Герона
    }
    override fun perimeter(): Double{
        return a + b + c
    }
}

data class Product(val id: Long, val name: String, val price: Double)

object Settings {
    var theme: String = "light"
    var fontSize: Int = 14
}

class Formatter {
    companion object {
        fun describe(fontSize: Int): String{
            return "шрифт: $fontSize pt"
        }
    }
}

class Email(val value: String) {
    val domain: String

    init {
        require(value.contains("@"))  { "Email должен содержать '@'" }
        require(value.isNotBlank())  { "Email не заполнен" }
        domain = value.substringAfter("@")
    }
}

abstract class Payment {
    abstract val name: String
    abstract fun pay(amount: Double): String
}

class CardPayment(val cardNumber: String) : Payment() {
    override val name = "Карта " + cardNumber
    override fun pay(amount: Double): String {
        return "списано %.2f рублей".format(amount)
    }
}

class CashPayment : Payment() {
    override val name = "Наличные"
    override fun pay(amount: Double): String {
        return "отдано %.2f".format(amount)
    }
}


fun main() {

    println("Задание 3. Иерархия `Animal` → `Dog`, `Cat` · наследование")
    val listAnimal: List<Animal> = listOf(Dog("Рекс"),
        Dog("Бен"),
        Cat("Мурзик"),
        Cat("Настя"))

    for (i in listAnimal){
        print(i.name + ": ")
        i.sound()
        println(" - " + i.description + " " + i.name)
    }


    println("\nЗадание 4. Абстрактная фигура · abstract")
    val sq = Square(4.0)
    val cir = Circle(5.0)
    val tri = Triangle(3.0, 4.0, 5.0)

    println(sq.info())
    println(cir.info())
    println(tri.info())


    println("\nЗадание 5. `data class` + `copy` · data-класс")
    val p1 = Product(1, "Грузовик", 15000.00)
    val p2 = Product(1, "Грузовик", 15000.00)
    val p3 = p1.copy(price = 16000.00)
    print("p1 == p2 - ")
    println(p1 == p2)
    print("p1 == p3 - ")
    println(p1 == p3)
    val (id, name, price) = p3
    println("p3: id - " + id + ", name - " + name + ", price - " + price)

    println("\nЗадание 6. Синглтон + companion · object")
    Settings.theme = "dark"
    println("Theme: " + Settings.theme)
    println(Formatter.describe(16))

    println("\nЗадание 7. Валидация в `init` · конструктор + init")
    val em = Email("Dima@gmail.com")
    println(em.value)
    println(em.domain)
    try {
        val em1 = Email("Dima")
        println(em.value)
        println(em.domain)
    }
    catch (e: IllegalArgumentException){
        println("Ошибка email: ${e.message}")
    }



    println("\nЗадание 8. Полиморфизм: платежи · abstract + override")
    val cost1 = CardPayment("**** 1234")
    val cost2 = CashPayment()
    println("Способ оплаты: " + cost1.name + ", " + cost1.pay(100.0))
    println("Способ оплаты: " + cost2.name + ", " + cost2.pay(100.0))









}