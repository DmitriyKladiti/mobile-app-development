## Задание 1. Обобщённый класс `Pair`

Создайте обобщённый класс `Pair<A, B>`, который хранит два значения разных типов. Добавьте метод `swap()`, возвращающий новый `Pair` с поменянными местами значениями.

```kotlin
// Ваша реализация:
class Pair<A, B>(val first: A, val second: B) {
    // TODO: реализуйте swap()
}

fun main() {
    val p = Pair("hello", 42)
    println(p.first)  // hello
    println(p.second) // 42
    // val swapped = p.swap()
    // println(swapped.first)  // 42
    // println(swapped.second) // hello
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_05/img/1.png)

---

## Задание 2. Ограничение типа и сортировка

Напишите обобщённую функцию `sortedDescending(list: List<T>)`, которая возвращает новый список, отсортированный по убыванию. Параметр `T` должен быть сравним (`Comparable`).

```kotlin
// Ваша реализация:
fun <T : Comparable<T>> sortedDescending(list: List<T>): List<T> {
    // TODO
    return emptyList()
}

fun main() {
    println(sortedDescending(listOf(3, 1, 4, 1, 5))) // [5, 4, 3, 1, 1]
    println(sortedDescending(listOf("b", "a", "c"))) // [c, b, a]
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_05/img/2.png)

---

## Задание 3. Ковариантность и `out`

Создайте класс `Repository<out T>` с методом `getAll(): List<T>`. Проверьте, что `Repository<String>` можно присвоить переменной типа `Repository<Any>`.

```kotlin
// Ваша реализация:
class Repository<out T>(private val items: List<T>) {
    fun getAll(): List<T> = items
}

fun main() {
    val stringRepo = Repository(listOf("a", "b"))
    // val anyRepo: Repository<Any> = stringRepo  // Должно компилироваться
    // println(anyRepo.getAll()) // [a, b]
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_05/img/3.png)

---

## Задание 4. Reified: фильтрация по типу

Напишите `inline`-функцию с `reified` параметром `filterByType(list: List<Any>,): List<T>`, которая возвращает только элементы типа `T`.

```kotlin
// Ваша реализация:
inline fun <reified T> filterByType(list: List<Any>): List<T> {
    // TODO
    return emptyList()
}

fun main() {
    val mixed = listOf(1, "hello", 2.5, "world", 3)
    val strings = filterByType<String>(mixed)
    println(strings) // [hello, world]
    val ints = filterByType<Int>(mixed)
    println(ints) // [1, 3]
}
```

## Вывод:

![](/Kotlin/homework/src/lesson_05/img/4.png)

---