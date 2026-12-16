//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

fun season(month: Int, day: Int): String = when
{
    month == 1 && day <= 31 -> "Зима"
    month == 2 && day <= 29 -> "Зима"
    month == 3 && day <= 31 -> "Весна"
    month == 4 && day <= 30 -> "Весна"
    month == 5 && day <= 31 -> "Весна"
    month == 6 && day <= 30 -> "Лето"
    month == 7 && day <= 31 -> "Лето"
    month == 8 && day <= 31 -> "Лето"
    month == 9 && day <= 30 -> "Осень"
    month == 10 && day <= 31 -> "Осень"
    month == 11 && day <= 30 -> "Осень"
    month == 12 && day <= 31 -> "Зима"
    else -> "Нет такой даты"
}

fun classifyTriangle(a: Double, b: Double, c: Double): String {
    if (a > b + c || c > b + a || b > a + c)
    {
        return "Не треугольник"
    }
    if (a == c && a == b && b == c)
    {
        return "Равносторонний"
    }
    if (a == c || a == b || b == c)
    {
        return "Равнобедренный"
    }
    return "Разносторонний"
}

fun ageCategory(age: Int): String = when (age) {
    in 0..2 -> "Младенец: " + age
    in 3..11 -> "Ребенок: " + age
    in 18..64 -> "Взрослый: " + age
    in 65..130 -> "Пожилой: " + age
    in 131..150 -> "Молодой в душе: " + age
    in 151..200 -> "Ультра мега гига хорош: " + age
    in 40000..40000 -> "Император человечества: " + age
    else -> "Некорректный возраст: " + age
}

fun dayName(n: Int?): String? = when (n) {
    1 -> "Понедельник"
    2 -> "Вторник"
    3 -> "Среда"
    4 -> "Четверг"
    5 -> "Пятница"
    6 -> "Суббота"
    7 -> "Воскресенье"
    else -> null
}

fun finalPrice(total: Double, isVip: Boolean): Double {
    var skidca: Double = 0.0
    if (isVip == true) skidca = 0.05
    when
    {
        total in 1000.0..4999.0 -> skidca = 0.05
        total in 5000.0..9999.0 -> skidca = 0.1
        total >= 10000.0 -> skidca = 0.15
    }
    return total * ( 1.0 - skidca)
}

fun main() {

    println("Задание 1. Оценка по баллам · `when` с диапазонами")

    var mark: Int = readln().toInt()
    when (mark) {
        in 90..100 -> "A (отлично)"
        in 80..89  -> "B (хорошо)"
        in 70..79  -> "C (удовлетворительно)"
        in 60..69  -> "D (слабо)"
        else       -> "F (не сдано)"
    }
    println("Оценка: $mark")

    println("Задание 2. Калькулятор · `when` с subject")
    print("Первое число: ")
    var a: Int = readln().toInt()
    print("Второе число: ")
    var b: Int = readln().toInt()
    print("Операция (+ - * /): ")
    var culk: String = readln()
    if (culk == "/" && b == 0)
    {
        println("Так нельзя!!!")
    }
    else
    {
        when (culk)
        {
            "+" -> println(a + b)
            "-" -> println(a - b)
            "*" -> println(a * b)
            "/" -> println(a / b)
        }
    }

    println("Задание 3. Сезон по дате · `when` без subject")
    var month: Int = 9
    var day: Int = 24
    println("Месяц - " + month + ", День - " + day)
    println(season(month, day))

    println("Задание 4. Тип треугольника · `if` + `when`")
    println(classifyTriangle(4.0, 5.0,4.0))
    println(classifyTriangle(444.0, 5.0,4.0))
    println(classifyTriangle(8.0, 8.0,7.0))
    println(classifyTriangle(4.0, 4.0,4.0))
    println(classifyTriangle(3.0, 5.0,4.0))

    println("Задание 5. Категория возраста · `when` с диапазонами")
    println(ageCategory(57))
    println(ageCategory(3))
    println(ageCategory(40000))
    println(ageCategory(-12000))

    println("Задание 6. День недели · nullable-возврат + Элвис")
    val dayy: Int? = readln().toIntOrNull()
    val result = dayName(dayy) ?: "некорректный номер"
    println(result)


    println("Задание 7. Скидка по сумме и статусу · `when` + `if` + `coerceAtMost`")
    println(finalPrice(13000.0, false))
    println(finalPrice(500.0, false))
    println(finalPrice(500.0, true))

}