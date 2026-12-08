## Задание 2. Класс `BankAccount` · инкапсуляция · easy

**Условие.** Реализуйте класс с **приватным** полем `balance: Double`. Публичные методы:

- `deposit(amount: Double)` — увеличить баланс; `amount > 0`, иначе `require(...)`;
- `withdraw(amount: Double)` — уменьшить; если `amount > balance` — `IllegalArgumentException`;
- `getBalance(): Double`.

```kotlin
// Пример:
// val acc = BankAccount(100.0)
// acc.deposit(50.0)         → balance = 150.0
// acc.withdraw(200.0)       → IllegalArgumentException
// acc.getBalance()          → 150.0

class BankAccount(initial: Double) {
    // TODO: private var balance
    // TODO: deposit, withdraw, getBalance
}

fun main() {
    // TODO: сценарий из примера
}
```

## Вывод:

Увеличить на "-":

![](/Kotlin/practice/src/practice_05/img/1.png)

Увеличить на "положительное":

![](/Kotlin/practice/src/practice_05/img/1_1.png)

Уменьшить:

![](/Kotlin/practice/src/practice_05/img/1_2.png)

Уменьшить на слишком большое:

![](/Kotlin/practice/src/practice_05/img/1_4.png)

