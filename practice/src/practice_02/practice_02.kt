package practice_02

fun add(a: Int, b: Int): Int {
    return a + b
}

fun sub(a: Int, b: Int): Int {
    return a - b
}

fun mul(a: Int, b: Int): Int {
    return a * b
}

fun div(a: Int, b: Int): Int? {
    if (b == 0) return null
    return a / b
}

fun digitSum(n: Int): Int {
    var nn: Int = Math.abs(n)
    var res: Int = 0
    //var index: Int = 0
    while (0 < nn)
    {
        res += nn % 10
        nn /= 10
        //++index
    }
    return res
}

fun main() {
    val a: Int = 5
    var b: Int = 7

    println(add(a, b))
    println(sub(a, b))
    println(mul(a, b))
    println(div(a, b))
    b = 0
    println(div(a, b))

    println("Задание 2. Чётные числа · `for` + `continue`")

    for (i in 1..20) {
        if (i % 3 == 0 || i % 5 == 0)
        {
            println(i)
        }
        else continue

    }

    println("Задание 3. Сумма цифр · `while`")
    val task3: Int = -161
    print(digitSum(task3))
}

