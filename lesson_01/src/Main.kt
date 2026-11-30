//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Задание 1 Профиль студента")

    val name: String = "Anna"
    var age: Int = 19
    var score: Double = 4.75
    var fired: Boolean = false
    var year: Int = 2

    println("Студент: $name\n" +
            "Возраст: $age\n" +
            "Средний балл: $score\n" +
            "Курс: $year\n" +
            "Отчислен: $fired")
    println("Курс: ${year+1}\n")
//    name = "Bill"
//    println("$name")

    println("\nЗадание 2 Что выведет?")

    val a = 10
    val b = 4
    val c = a / b
    val d = a / b.toDouble()
    val e = "10" + 4
//    val f = 10 + "4"
    println("$c | $d | $e ")//| $f")

    println("\nЗадание 3 Обмен значений")

    var x: Int = 5
    var y: Int = 12
    println("X = $x\nY = $y")
    x = x + y
    y = x - y
    x = x - y
    println("X = $x\nY = $y")


    println("\nЗадание 4 Минуты → часы и минуты")

    var time: Int = readln().toIntOrNull() ?: error("Нужно целое число")

    println("Ввод: $time")
    print("Вывод: ${time / 60} часов")
    if (time % 60 != 0)
    {
        println("${time % 60} минут")
    }

    println("\nЗадание 5 Безопасное чтение суммы")

    var many: Double = readln().replace(',','.').toDoubleOrNull() ?: error("Ошибка: введите число")
    println("Сумма: ${"%.2f".format(many)} Р\n" +
            "НДС: ${"%.2f".format(many * 0.2)} Р\n" +
            "Итого: ${"%.2f".format(many * 1.2)} Р")

    println("\nЗадание 6 Стоимость поездки\n")

    println("Растояние: ")
    var rast: Double = readln().toDoubleOrNull() ?: error("Ошибка: введите число")
    println("Расход на 100 км: ")
    var rash: Double = readln().toDoubleOrNull() ?: error("Ошибка: введите число")
    println("Цена за литр: ")
    var cost: Double = readln().toDoubleOrNull() ?: error("Ошибка: введите число")

    println("\nПотребуется: ${"%.2f".format((rast / 100) * rash)}")
    println("Стоимость: ${"%.2f".format((rast / 100) * rash * cost)}")
    println("За 1 км: ${"%.2f".format(((rast / 100) * rash * cost) / rast)}")


    println("Задание 7 «Красивое» число")

    var numb: String = readln()

    println("Длинна: ${numb.length}")
    println("Сумма: ${numb.sumOf{it.digitToInt()}}")
    println("Обратное: ${numb.reversed().toInt()}")


    println("Задача 8 Безопасный курс валют")

    print("Ввод: ")
    var dorr: Double = readln().toDoubleOrNull() ?: error("Ошибка: введите число")
    if (dorr <= 0.0) error("Ошибка: меньше нуля")
    print("Курс: ")
    var cours: Int = readln().toIntOrNull() ?: error("Ошибка: введите число")
    println("В рублях: ${"%.2f".format(dorr)}")
    println("В долларах: ${"%.2f".format(dorr / cours)} $")
    println("В евро: ${"%.2f".format(dorr / (cours * 1.08))} €")


    println("Задача 9 Мини-анкета с проверкой")

    var name1: String = readln().trim()
    if (name1.isEmpty()) error("Ошибка: пустая строка")
    var year1: Int = readln().toIntOrNull() ?: error("Ошибка: введите число")
    if (year1 < 1900 || year1 > 2026) error("Ошибка: некорректный год")
    var city: String = readln().trim()
    if (city.isEmpty()) error("Ошибка: пустая строка")

    println("===Анкета===" +
            "\nИмя: $name1" +
            "\nГод: $year1" +
            "\nГород: $city")

}