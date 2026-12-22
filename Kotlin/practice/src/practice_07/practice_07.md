## Задание 1. Базовая лямбда

Напишите лямбду isPositive: (Int) -> Boolean, возвращающую true, если число больше нуля. Проверьте её на нескольких значениях.

```kotlin
// Ваша реализация:
val isPositive: (Int) -> Boolean = { /* TODO */ false }

fun main() {
    // println(isPositive(5))   // true
    // println(isPositive(0))   // false
    // println(isPositive(-3))  // false
}
```

## Вывод:

![](/Kotlin/practice/src/practice_07/img/1.png)

## Задание 2. Своя функция высшего порядка

Реализуйте функцию applyTwice(x: Int, f: (Int) -> Int): Int, которая применяет функцию f к x дважды: f(f(x)).

```kotlin
// Ваша реализация:
fun applyTwice(x: Int, f: (Int) -> Int): Int {
    // TODO
    return x
}

fun main() {
    // println(applyTwice(3) { it * 2 })   // 12  (3*2=6, 6*2=12)
    // println(applyTwice(5) { it + 1 })   // 7   (5+1=6, 6+1=7)
}
```

## Вывод:

![](/Kotlin/practice/src/practice_07/img/2.png)

## Задание 3. Замыкание-счётчик

Напишите функцию makeAccumulator(start: Int): (Int) -> Int, возвращающую лямбду, которая прибавляет переданное значение к накопленной сумме и возвращает её.

```kotlin
// Ваша реализация:
fun makeAccumulator(start: Int): (Int) -> Int {
    // TODO
    return { it }
}

fun main() {
    // val acc = makeAccumulator(10)
    // println(acc(5))   // 15
    // println(acc(3))   // 18
    // println(acc(10))  // 28
}
```

## Вывод:

![](/Kotlin/practice/src/practice_07/img/3.png)

## Задание 4. Лямбда с получателем

Реализуйте функцию configurePerson(block: Person.() -> Unit): Person, которая создаёт Person, применяет к нему block и возвращает его.

```kotlin
class Person {
    var name: String = ""
    var age: Int = 0
    override fun toString() = "Person(name=$name, age=$age)"
}

// Ваша реализация:
fun configurePerson(block: Person.() -> Unit): Person {
    // TODO
    return Person()
}

fun main() {
    // val p = configurePerson {
    //     name = "Ivan"
    //     age = 25
    // }
    // println(p) // Person(name=Ivan, age=25)
}
```

## Вывод:

![](/Kotlin/practice/src/practice_07/img/4.png)

## Задание 5. Цепочка операций над коллекцией

Дан список чисел. С помощью лямбд и функций коллекций:

1. оставьте только чётные,
2. возведите каждое в квадрат,
3. отсортируйте по убыванию,
4. возьмите первые 3,
5. выведите результат.

```kotlin
fun main() {
    val nums = listOf(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5)

    // Ожидаемый результат: [64, 36, 16]
    val result = nums
        // TODO: допишите цепочку

    // println(result)
}
```




