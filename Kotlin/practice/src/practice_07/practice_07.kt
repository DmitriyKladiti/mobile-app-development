package practice_07

fun applyTwice(x: Int, f: (Int) -> Int): Int {
    return f(f(x))
}

fun makeAccumulator(start: Int): (Int) -> Int {
    var sum = start
    return { x -> sum += x
        sum }
}

class Person {
    var name: String = ""
    var age: Int = 0
    override fun toString() = "Person(name=$name, age=$age)"
}

// Ваша реализация:
fun configurePerson(block: Person.() -> Unit): Person {
    val p = Person()
    p.block()
    return p
}

fun main() {

    println("\nЗадание 1. Базовая лямбда\n")

    val isPositive: (Int) -> Boolean = {a: Int -> if (a <= 0) false else true}

    println(isPositive(5))   // true
    println(isPositive(0))   // false
    println(isPositive(-3))  // false

    println("\nЗадание 2. Своя функция высшего порядка\n")

    println(applyTwice(3) { it * 2 })   // 12  (3*2=6, 6*2=12)
    println(applyTwice(5) { it + 1 })   // 7   (5+1=6, 6+1=7)

    println("\nЗадание 3. Замыкание-счётчик\n")

    val acc = makeAccumulator(10)
    println(acc(5))   // 15
    println(acc(3))   // 18
    println(acc(10))  // 28

    println("\nЗадание 4. Лямбда с получателем\n")

    val p = configurePerson {
        name = "Ivan"
        age = 25
    }
    println(p) // Person(name=Ivan, age=25)

}