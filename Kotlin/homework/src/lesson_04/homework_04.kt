package lesson_04
import kotlin.properties.Delegates

interface Logger {
    fun log(msg: String)
}

class ConsoleLogger : Logger {
    override fun log(msg: String) {
        println("Вы пока делайте практику, а у меня пара в академии!")
    }
}

class Service(logger: Logger) : Logger by logger {
    fun doWork() { log("начали работу") }
}

class Profile {
    val createId: Long by lazy{
        println("генерация id")
        System.currentTimeMillis()
    }
    var name: String by Delegates.observable("гость") {_, old, new ->
        println("name: '$old' -> '$new'")
    }
}

class Outer(val x: Int) {
    class Nested { fun hello(): String = "Nested" }
    inner class Inner { fun getX(): Int = x }
}

class Box<T>(var value: T) {
    fun getT(): T = value
    fun setT(newValue: T) { value = newValue }
    fun <R> map(f: (T) -> R): Box<R> = Box(f(value))
}

data class OrderItem(val name: String, val price: Double, val qty: Int)

sealed class OrderStatus {
    data class New(val createdAt: Long) : OrderStatus()
    data class Paid(val amount: Double) : OrderStatus()
    data class Shipped(val tracking: String) : OrderStatus()
    object Cancelled : OrderStatus()
}

data class Order(val id: Long, val items: List<OrderItem>) {
    fun total(): Double = items.sumOf { it.price * it.qty }
}

interface OrderProcessor {
    fun process(order: Order): OrderStatus
}

class SimpleOrderProcessor : OrderProcessor {
    override fun process(order: Order): OrderStatus {
        val sum = order.total()
        return if (sum < 1000.0) {
            OrderStatus.New(System.currentTimeMillis() / 1000)
        } else {
            OrderStatus.Paid(sum)
        }
    }
}

fun describe(s: OrderStatus): String = when (s) {
    is OrderStatus.New -> "Новый заказ"
    is OrderStatus.Paid -> "Оплачен на ${s.amount}"
    is OrderStatus.Shipped -> "Отправлен, трек: ${s.tracking}"
    OrderStatus.Cancelled -> "Отменён"
}

interface Formatter {
    fun format(text: String) : String
}

class UpperFormatter() : Formatter {
    override fun format(text: String) : String = text.lowercase()
}

class PrefixFormatter(val prefix: String) : Formatter {
    override fun format(text: String) : String = prefix + text
}

class Pipeline(formatter: Formatter) : Formatter by formatter {
    fun run(text: String): String = format(text)
}

fun main() {

    println("Задание 14. Делегирование `by` · делегирование реализации")

    val ConLog = ConsoleLogger();
    val Serv = Service(ConLog)
    Serv.doWork()

    println("Задание 15. Делегированные свойства `lazy` + `observable` · by")

    val human = Profile()
    println(human.createId)
    human.name = "Аня"
    human.name = "Анна"

    println("Задание 16. Вложенный и внутренний класс · nested vs inner")

    val out = Outer.Nested();
    val inn = Outer(56).Inner();
    println(out.hello())
    println(inn.getX())

    println("Задание 17. Обобщённый `Box<T>` · generics")

    println(Box(5).map { it * 2 }.getT())
    println(Box("Kotlin").getT())

    println("Задание 18. Мини-программа: обработчик заказов · sealed + интерфейс + data")

    val processor: OrderProcessor = SimpleOrderProcessor()

    val order1 = Order(
        id = 1L,
        items = listOf(OrderItem("Ручка", 50.0, 10))   // 500.0
    )
    val order2 = Order(
        id = 2L,
        items = listOf(
            OrderItem("Ноутбук", 2000.0, 1),
            OrderItem("Мышь", 500.0, 1)
        )                                              // 2500.0
    )

    for (order in listOf(order1, order2)) {
        val status = processor.process(order)
        println("Заказ ${order.id}: ${order.total()} → ${describe(status)}")
    }

    println("Задание 19. Мини-программа: «плагины» для форматирования · интерфейс + делегирование")

    var text1 = "HELLO"
    println(text1)
    val pip = Pipeline(UpperFormatter())
    text1 = pip.format(text1)
    println(text1)
    val pip2 = Pipeline(PrefixFormatter("NOT "))
    text1 = pip2.format(text1)
    println(text1)












}