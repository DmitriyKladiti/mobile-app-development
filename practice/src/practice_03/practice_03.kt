package practice_03


fun main() {

    // Задание 1. Создать и напечатать массив · создание

    var arr = intArrayOf(10, 20, 30, 40, 50)
    println("Количество элементов: ${arr.size}")
    println("Последний элемент: ${arr[arr.lastIndex]}")
    println("Первый элемент: ${arr[0]}")
    println("Весь массив: ${arr.contentToString()}")

    // Задание 2. Сумма и среднее · перебор

    arr = intArrayOf(4, 8, 15, 16, 23, 42)
    println("\nsum (builtin): ${arr.sum()}")
    println("avg (builtin): ${arr.average()}")
    var arrs: Int = 0
    for (x in arr) { arrs += x }
    println("sum (manual): ${arrs}")
    println("avg (manual): ${arrs.toDouble() / arr.size}")


}
