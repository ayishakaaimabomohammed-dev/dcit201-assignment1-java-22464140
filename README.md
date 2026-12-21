# DCIT 201 Task 1: Object-Oriented Programming Principles in Java

**Name:** Mohammed Ayisha Kaa-Imabo
**Student ID:** 22464140
**Repository link:** https://github.com/ayishakaaimabomohammed-dev/dcit201-assignment1-java-22464140.git

This repository has four questions, one for each principle of object-oriented programming.

| Question | Principle | Folder |
|---|---|---|
| 1 | Encapsulation (Mobile Money Wallet) | q1-encapsulation |
| 2 | Inheritance (Transport Fares) | q2-inheritance |
| 3 | Polymorphism (Staff Payroll) | q3-polymorphism |
| 4 | Abstraction (Student Notification Service) | q4-abstraction |

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
--- Wallets created ---
Ama Mensah (024****567): GHS 0.00
Kofi Boateng (027****567): GHS 0.00

--- Deposits ---
Ama deposits 8000 (valid): true
Ama deposits -100 (invalid): false
Ama deposits 0 (invalid): false

--- Withdrawals ---
Ama withdraws 500 with wrong PIN: false
Ama withdraws 1000 with right PIN: true
Ama's balance is now: 7000.0

--- Transfers ---
Ama transfers 2000 to Kofi: true
Ama's balance is now: 5000.0
Kofi's balance is now: 2000.0
Ama transfers to nobody (null): false
Ama transfers to herself: false

--- Rules that should fail ---
Kofi has 2000.0 and tries to withdraw 3000: false
Ama has 5000.0 but tries to withdraw 2500 (3000 already used, limit is 5000.0): false

--- PIN change ---
Kofi changes PIN with wrong old PIN: false
Kofi changes PIN to a 2 digit PIN: false
Kofi changes PIN correctly: true
Kofi withdraws 100 with the old PIN: false
Kofi withdraws 100 with the new PIN: true

--- Invalid wallets ---
Caught bad phone number: Phone number must be 10 digits and start with 0
Caught bad PIN: PIN must be exactly 4 digits

--- Final wallets ---
Ama Mensah (024****567): GHS 5000.00
Kofi Boateng (027****567): GHS 1900.00
Ama's transactions: 3
Kofi's transactions: 2
```

### Why there is no setBalance() and no getPin()

**No setBalance():** A setter would let any other class change the balance to any number it likes, for example `wallet.setBalance(1000000)`, without any rules being checked. In my class the balance can only change through `deposit`, `withdraw` and `transfer`. Those methods check that the amount is more than 0, that the PIN is right, that there is enough money and that the daily limit is not broken. They also update `withdrawnToday` and `transactionCount`. A setter would skip all of that.

**No getPin():** A getter would hand the secret PIN to any code that asks for it. The outside code never needs to see the PIN. It only needs to know whether a PIN it typed in is correct, and the class answers that inside `withdraw` and `changePin`.

**What could go wrong if balance were public:** Any class could write `wallet.balance = 1000000` and create free money, or write `wallet.balance = -500` and make the balance negative. It could also reduce another person's balance. The checks for the amount, the PIN and the daily limit would be skipped, and `transactionCount` would no longer match what really happened. Because the balance could be changed from anywhere in the program, it would also be very hard to find the code that caused a wrong balance.



## Question 2: Inheritance



## Question 3: Polymorphism



## Question 4: Abstraction

