## Задание 3. Иерархия `Animal` → `Dog`, `Cat` · наследование · mid

**Условие.** Объявите `open class Animal(val name: String)` с `open fun sound(): String` и `open val description: String`. Наследники `Dog` и `Cat` переопределяют `sound()` и `description`. В `main` создайте список `List<Animal>` из двух собак и двух котов, пройдите циклом и напечатайте `name`, `sound`, `description` для каждого.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/1.png)

## Задание 4. Абстрактная фигура · abstract · mid

**Условие.** Объявите `abstract class Shape` с абстрактными `area()`, `perimeter()` и обычным методом `info(): String` (используйте `this::class.simpleName`). Реализуйте `Circle`, `Square`, `Triangle`. В `main` — список фигур, распечатать `info()` для каждой.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/2.png)

## Задание 5. `data class` + `copy` · data-класс · easy

**Условие.** Создайте `data class Product(val id: Long, val name: String, val price: Double)`. В `main`:

- создайте два объекта с одинаковыми значениями, сравните через `==`;
- создайте копию через `.copy(price = ...)`;
- распакуйте объект через деструктуризацию и напечатайте.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/3.png)

## Задание 6. Синглтон + companion · object · easy

**Условие.** Объявите `object Settings` с `var theme: String = "light"` и `var fontSize: Int = 14`. В `class Formatter` добавьте `companion object` с `fun describe(fontSize: Int): String`, возвращающей `"шрифт $fontSize pt"`. В `main` поменяйте тему через `Settings.theme`, напечатайте её; вызовите `Formatter.describe(16)`.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/4.png)

## Задание 7. Валидация в `init` · конструктор + init · mid

**Условие.** Реализуйте класс `Email(val value: String)`. В `init`-блоке проверьте, что строка содержит `@` и не пуста. Если нет — `IllegalArgumentException` с понятным сообщением. Добавьте свойство `domain: String` (часть после `@`), вычисляемое в `init` через `substringAfter("@")`.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/5.png)

## Задание 8. Полиморфизм: платежи · abstract + override · mid

**Условие.** Объявите `abstract class Payment` с абстрактным `fun pay(amount: Double): String` и свойством `abstract val name: String`. Реализуйте `CardPayment(val cardNumber: String)` и `CashPayment`. В `main` — список `List<Payment>` из двух способов, вызовите `pay(100.0)` для каждого, напечатайте `name` и результат.

## Вывод:

![](/Kotlin/homework/src/lesson_03/img/6.png)



