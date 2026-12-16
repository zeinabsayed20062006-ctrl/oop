
package question1

class BankAccount(val accountID: String, var balance: Double) {

    constructor() : this("", 0.0)

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${amount.toInt()} -> New balance: ${balance.toInt()}")
    }

    fun withdraw(amount: Double) {
        if (balance >= amount) {
            balance -= amount
            println("Withdrew ${amount.toInt()} -> New balance: ${balance.toInt()}")
        } else {
            println("Error: Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}
