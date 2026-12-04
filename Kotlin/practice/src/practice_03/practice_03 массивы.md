### Задание 1. Создать и напечатать массив · создание + `contentToString` · easy

**Условие.** Создайте массив из пяти целых чисел `{10, 20, 30, 40, 50}`. Выведите:

- количество элементов;
- первый и последний элементы;
- весь массив через `contentToString()`.

```kotlin
// Пример вывода:
// size = 5
// first = 10, last = 50
// [10, 20, 30, 40, 50]

fun main() {
    val nums = intArrayOf(10, 20, 30, 40, 50)
    // TODO: вывести size, nums[0], nums[nums.lastIndex], contentToString()
}
```

## Вывод:

![](/Kotlin/practice/src/practice_03/img/1.png)

### Задание 2. Сумма и среднее · перебор + `sum`/`average` · easy

**Условие.** Дан массив `intArrayOf(4, 8, 15, 16, 23, 42)`. Посчитайте сумму и среднее. Затем реализуйте ту же логику **вручную** циклом `for` и сравните результаты.

```kotlin
// Пример вывода:
// sum (builtin) = 108
// avg (builtin) = 18.0
// sum (manual)  = 108
// avg (manual)  = 18.0

fun main() {
    val nums = intArrayOf(4, 8, 15, 16, 23, 42)

    // TODO: nums.sum(), nums.average()

    // TODO: вручную через for (x in nums) { total += x }, затем total.toDouble() / nums.size

    // TODO: напечатать оба варианта и убедиться, что совпадают
}
```

## Вывод:

![](/Kotlin/practice/src/practice_03/img/2.png)
