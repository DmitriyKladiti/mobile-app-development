## Задание 14. Делегирование `by` · делегирование реализации · mid

**Условие.** Объявите интерфейс `Logger { fun log(msg: String) }` и класс `ConsoleLogger : Logger`. Класс `Service(logger: Logger) : Logger by logger` добавляет метод `doWork()`, внутри вызывает `log("...")`. В `main` создайте `Service(ConsoleLogger())` и вызовите `doWork`.

```kotlin
// Пример:
// [console] начали работу

interface Logger {
    // TODO
}

class ConsoleLogger : Logger {
    // TODO
}

class Service(logger: Logger) : Logger by logger {
    // TODO: fun doWork() { log("начали работу") }
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/1.png)

---

### Задание 15. Делегированные свойства `lazy` + `observable` · by · mid

**Условие.** Реализуйте класс `Profile`, в котором:

- `id: Long by lazy { ... }` — вычисляется один раз, внутри напечатайте `"генерация id"` и верните любое число;
- `nickname: String by Delegates.observable("гость") { _, old, new -> ... }` — при установке печатает `"nickname: 'old' -> 'new'"`.

В `main` обратитесь к `id` дважды (убедитесь, что печать произошла один раз), затем установите `nickname` дважды.

```kotlin
// Пример:
// генерация id
// 42
// 42
// nickname: 'гость' -> 'Анна'
// nickname: 'Анна' -> 'Аня'

import kotlin.properties.Delegates

class Profile {
    // TODO: id by lazy, nickname by Delegates.observable
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/2.png)

---

## Задание 16. Вложенный и внутренний класс · nested vs inner · easy

**Условие.** Объявите `class Outer(val x: Int)`:

- вложенный `class Nested` с методом `hello(): String = "Nested"`;
- внутренний `inner class Inner` с методом `getX(): Int = x`.

В `main` создайте оба и напечатайте результаты.

```kotlin
// Пример:
// Nested
// 42

class Outer(val x: Int) {
    // TODO: class Nested { ... }
    // TODO: inner class Inner { ... }
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/3.png)

---

## Задание 17. Обобщённый `Box<T>` · generics · mid

**Условие.** Реализуйте `class Box<T>(var value: T)` с методами `get(): T`, `set(v: T)`, `map(f: (T) -> R): Box<R>`. В `main` создайте `Box(5)`, преобразуйте через `map { it * 2 }` и напечатайте содержимое; создайте `Box("Kotlin")`.

```kotlin
// Пример:
// Box(5).map { it * 2 }.get() → 10
// Box("Kotlin").get()          → Kotlin

class Box<T>(var value: T) {
    // TODO: get, set
    // TODO: fun <R> map(f: (T) -> R): Box<R> = Box(f(value))
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/4.png)

---

## Задание 18. Мини-программа: обработчик заказов · sealed + интерфейс + data · hard

**Условие.** Соберите мини-модель заказа:

- `data class OrderItem(val name: String, val price: Double, val qty: Int)`;
- `sealed class OrderStatus` (см. задание 12);
- `interface OrderProcessor { fun process(order: Order): OrderStatus }`;
- `class SimpleOrderProcessor` — реализует `process`, возвращает `New` при сумме < 1000, иначе `Paid`.

`data class Order(val id: Long, val items: List<OrderItem>)` с методом `total(): Double` (сумма `price * qty`).

В `main` создайте пару заказов и обработайте их, напечатав `describe(status)` (можно переиспользовать функцию из задания 12).

```kotlin
// Пример:
// Заказ 1: 500.0 → Новый заказ
// Заказ 2: 2500.0 → Оплачен на 2500.0

data class OrderItem(val name: String, val price: Double, val qty: Int)

sealed class OrderStatus {
    // TODO
}

data class Order(val id: Long, val items: List<OrderItem>) {
    // TODO: total()
}

interface OrderProcessor {
    fun process(order: Order): OrderStatus
}

class SimpleOrderProcessor : OrderProcessor {
    // TODO
}

fun describe(s: OrderStatus): String {
    // TODO
    TODO()
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/5.png)

---

## Задание 19. Мини-программа: «плагины» для форматирования · интерфейс + делегирование · hard

**Условие.** Реализуйте:

- `interface Formatter { fun format(text: String): String }`;
- `class UpperFormatter`, `class PrefixFormatter(val prefix: String)`;
- `class Pipeline(formatter: Formatter) : Formatter by formatter` с методом `run(text: String): String = format(text)`.

В `main` соберите две «цепочки» и напечатайте результат.

```kotlin
// Пример:
// UpperFormatter → HELLO
// PrefixFormatter(">> ") → >> hello

interface Formatter {
    // TODO
}

class UpperFormatter : Formatter {
    // TODO
}

class PrefixFormatter(val prefix: String) : Formatter {
    // TODO
}

class Pipeline(formatter: Formatter) : Formatter by formatter {
    fun run(text: String): String = format(text)
}

fun main() {
    // TODO
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_04/img/6.png)

---




