## Задание 11. Интерфейсы Shape + Named · интерфейсы · easy
Условие. Объявите интерфейсы:

- Shape с fun area(): Double;
- Named с val name: String.

Класс Circle(radius) реализует оба. Также добавьте в Shape 
метод по умолчанию fun describe(): String = "Фигура: ${area()}".
В main создайте круг и вызовите area, name, describe.

## Вывод:

![](/Kotlin/practice/src/practice_06/img/1.png)

## Задание 12. sealed class — статус заказа · sealed · mid

Условие. Объявите sealed class OrderStatus с вариантами:

- data class New(val createdAt: Long);
- data class Paid(val amount: Double);
- data class Shipped(val tracking: String);
- object Cancelled.

Функция describe(s: OrderStatus): String возвращает текст 
по варианту. Используйте when без else.

## Вывод:

![](/Kotlin/practice/src/practice_06/img/2.png)

##

##
