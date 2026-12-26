package lesson_05

class Pair<A, B>(val first: A, val second: B) {
    fun swap(): Pair <B, A> {
        return Pair(second, first)
    }
}

fun <T : Comparable<T>> sortedDescending(list: List<T>): List<T> {
    return list.sortedDescending()
}

class Repository<out T>(private val items: List<T>) {
    fun getAll(): List<T> = items
}

inline fun <reified T> filterByType(list: List<Any>): List<T> {
    var result = mutableListOf<T>()
    for (i in list){
        if (i is T) {
            result.add(i)
        }
    }
    return result
}

fun main() {

    println("Задание 1. Обобщённый класс `Pair`")

    val p = Pair("hello", 42)
    println(p.first)  // hello
    println(p.second) // 42
    val swapped = p.swap()
    println(swapped.first)  // 42
    println(swapped.second) // hello

    println("Задание 2. Ограничение типа и сортировка")

    println(sortedDescending(listOf(3, 1, 4, 1, 5))) // [5, 4, 3, 1, 1]
    println(sortedDescending(listOf("b", "a", "c"))) // [c, b, a]

    println("Задание 3. Ковариантность и `out`")

    val stringRepo = Repository(listOf("a", "b"))
    val anyRepo: Repository<Any> = stringRepo  // Должно компилироваться
    println(anyRepo.getAll()) // [a, b]

    println("Задание 4. Reified: фильтрация по типу")

    val mixed = listOf(1, "hello", 2.5, "world", 3)
    val strings = filterByType<String>(mixed)
    println(strings) // [hello, world]
    val ints = filterByType<Int>(mixed)
    println(ints) // [1, 3]

}