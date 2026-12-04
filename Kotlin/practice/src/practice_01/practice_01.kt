package practice_01

// Задание 1. Карточка пользователя

fun main() {
    var name: String = "Anna";
    var age: Int = 25;
    var rost: Double = 1.75;
    var act: Boolean = true;

    println("Name: $name\nAge: $age\nRost: $rost\nActive: act");


// Задание 2. Калькулятор прямоугольника


    print("H = ");
    var h = readln().toDouble();
    //println("$h")
    print("L = ");
    var l = readln().toDouble();
    val S = h * l;
    val P = 2 * (h + l);
    println("S = $S")
    println("P = $P")


// Задание 3. Температура по Фаренгейту


    print("C = ");
    var c = readln().toDouble();
    var f = (c * 9/5) + 32;
    print("F = $f");


// Задание 4. Безопасный ввод возраста


    println("Your age? ");
    var age1 = readln().toIntOrNull();
    if (age1 == null)
    {
        print("null");
    }
    else if (age1 < 18)
    {
        print("not!!!");
    }
    else print("yes ;)");


// Задание 5. Сумма чисел из одной строки


    print("Summ number: ");
    var number = readln().trim().split(" ").map{ it.toInt() };
    var s = number.sum();
    var mean: Double = (s / number.size).toDouble();
    println("Summ: $s");
    println("Mean: %.2f".format(mean));


// Задача 7. Конвертер валют с комиссией


    print("Rub: ");
    val rub = readln().toDouble();
    print("Dollar cours (rub = 1\$): ");
    val dol_cur = readln().toDouble();

    println("Rub Summ: %.2f".format(rub) + " Rub");
    val comm: Double = rub * 0.015;
    println("Comm: %.2f".format(comm) + " Rub (1.5%)");

    val gett: Double = rub - comm;
    println("Rub get: %.2f".format(gett) + " Rub");

    val in_doll: Double = gett / dol_cur;
    println("Rub get: %.2f".format(in_doll) + "\$ Rub");

}






