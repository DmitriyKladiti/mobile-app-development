package practice_06

// Пример:
// name = Круг
// area = 12.57
// describe = Фигура: 12.57

interface Shape {
    fun area(): Double;
}

interface Named {
    var name: String;
}

class Circle(val radius: Double) : Shape, Named {
    override var name = "Круг!";
    override fun area(): Double {
        return Math.PI * radius * radius
    }

}

// Пример:
// describe(OrderStatus.New(1700000000)) → Новый заказ
// describe(OrderStatus.Paid(1500.0))    → Оплачен на 1500.0
// describe(OrderStatus.Cancelled)       → Отменён

sealed class OrderStatus {
    data class New(val createdAt: Long): OrderStatus();
    data class Paid(val amount: Double): OrderStatus();
    data class Shipped(val tracking: String): OrderStatus();
    object Cancelled: OrderStatus();
}

fun describe(s: OrderStatus): String = when (s) {
    is OrderStatus.New -> "Новый заказ: " + s.createdAt;
    is OrderStatus.Paid -> "Новый заказ на: " + s.amount;
    is OrderStatus.Shipped -> "Номер: " + s.tracking;
    is OrderStatus.Cancelled -> "Отменен!";
}

fun main() {
    var circule = Circle(2.0);
    println("Фигура " + circule.name);
    println("Площадь %.2f".format(circule.area()));

    println(describe(OrderStatus.New(1700000000)))
    println(describe(OrderStatus.Paid(1500.0)))
    println(describe(OrderStatus.Shipped("DVC-1957")))
    println(describe(OrderStatus.Cancelled))
}