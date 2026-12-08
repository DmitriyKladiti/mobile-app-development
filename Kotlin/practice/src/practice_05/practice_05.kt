package practice_05



class BankAccount(initial: Double) {
    private var balance: Double = initial
    // TODO: deposit, withdraw, getBalance
    fun deposit(amount: Double){
        require(amount > 0.0) { "нельзя не пополнить баланс или уменьшить в пополнении" }
        balance += amount
    }
    fun withdraw(amount: Double){
        require(amount < balance) { "нельзя уменьшить балансв минус" }
        balance -= amount
    }
    fun getBalance() : Double{
        return balance
    }
}

fun main() {
    var bal = BankAccount(5000.00)
    println(bal.getBalance())
    bal.withdraw(100000.0)
    println(bal.getBalance())

}