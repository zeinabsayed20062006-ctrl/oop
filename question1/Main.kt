
package question1

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    println("Account ${account.accountID} created with balance: ${account.balance.toInt()}")
    account.deposit(500.0)
    account.withdraw(400.0)
    accountwithdraw(2000.0)

    val account2 = BankAccount()
}

