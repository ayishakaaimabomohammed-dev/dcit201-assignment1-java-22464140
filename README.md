# DCIT 201-ASSIGNMENT-JAVA: Object-Oriented Programming Principles in Java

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
## What you need

Java 16 or newer (JDK 17 or 21 is recommended). Each question is in its own folder and is compiled and run separately, as shown in its section below.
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

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Details and fare for a 20.0 km trip

Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare: GHS 19.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare: GHS 48.00

Reg: GW-4321-24 | Capacity: 50 | Company: Golden Coach
Fare: GHS 70.00

Reg: GW-8765-24 | Capacity: 30 | Company: Golden Coach | Wi-Fi: Yes
Fare: GHS 105.00
```

### Class hierarchy

```
Vehicle
 |-- Trotro
 |-- Taxi
 |-- IntercityBus
      |-- VipBus
```

`Trotro`, `Taxi` and `IntercityBus` all extend `Vehicle`. `VipBus` extends `IntercityBus`, so a `VipBus` is an `IntercityBus` and also a `Vehicle`.

### Trying to override getRegistrationNumber() in Taxi

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

The compiler gave this error:

```
Taxi.java:45: error: getRegistrationNumber() in Taxi does not override or implement a method from a supertype
@Override
^
Taxi.java:47: error: cannot find symbol
    return "TAXI-" + super.getRegistrationNumber();
                          ^
  symbol: method getRegistrationNumber()
Taxi.java:5: error: compact source file does not have main method in the form of void main() or void main(String[] args)
public class Taxi extends Vehicle {
^
VehicleTest.java:12: error: cannot find symbol
        vehicles[1] = new Taxi("GT-5678-24", 10.0, true);
                          ^
  symbol:   class Taxi
  location: class VehicleTest
4 errors
```

**Explanation:** In `Vehicle`, the method is declared `public final String getRegistrationNumber()`. The word `final` on a method means no subclass is allowed to override it. The compiler therefore refuses to compile `Taxi`, and the message says "overridden method is final". This is useful because a registration number identifies a vehicle, so no subclass should be able to change how it is reported. After the experiment I removed the method again, so the submitted code compiles.



## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
--- All staff ---
ID: E001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3500.00
ID: E002 | Name: Kofi Boateng | Role: Hourly | Pay: GHS 3800.00
ID: E003 | Name: Esi Owusu | Role: Commission | Pay: GHS 2500.00
ID: E004 | Name: Abena Ofori | Role: Intern | Pay: GHS 1200.00

--- Total payroll ---
Total: GHS 11000.00

--- Bonus for Ama Mensah ---
Default bonus (10%): GHS 350.00
Bonus of 15%: GHS 525.00

--- Descriptions ---
Ama Mensah is on a fixed amount
Kofi Boateng worked 180.0 hours
Esi Owusu sold GHS 20000.00
Abena Ofori is on a fixed amount
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism (method overloading):** The two `calculateBonus` methods in `Payroll` have the same name but different parameters: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler decides which one to use while the program is being compiled, by looking at the number of arguments in the call.

**Run-time polymorphism (method overriding):** The subclasses override methods from `Employee`. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()`, and all three subclasses override `getRole()`. When one of these methods is called on an `Employee` variable, Java decides *while the program is running* which version to use, based on the real object. This happens in these places:

- the `staff[i].calculatePay()` call inside `Payroll.totalPayroll`
- the `getRole()` and `calculatePay()` calls inside `Employee.toString()`
- the loop in `PayrollTest` that prints each employee

`describe()` uses `instanceof` to check types. That is a different technique from polymorphism. It is needed there because `Employee` does not have `getHoursWorked()` or `getSalesTotal()`.

### Why each employee prints the correct role

The type of the array is `Employee[]`, so the compiler only lets me call methods that exist in `Employee`, such as `getRole()` and `calculatePay()`. But each slot in the array holds an object that was created with `new HourlyEmployee(...)`, `new CommissionEmployee(...)` and so on, and every object remembers which class it really belongs to. When `toString()` calls `getRole()`, Java looks at the real object and runs that class's own version of `getRole()`. That is why the intern prints "Intern" and the hourly worker prints "Hourly", even though the array type is `Employee[]`. It works for `toString()` because it calls the methods `getRole()` and `calculatePay()` instead of reading the fields. Methods can be overridden but fields cannot.



## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
--- Sending all notifications ---
SENT [SMS] To: 0241234567 | Message: Lectures resume on Monday. | Cost: GHS 0.05
SENT [Email] To: ama@st.ug.edu.gh | Message: Fees deadline is Friday. | Cost: GHS 0.00
SENT [Push] To: tok_abcdefgh | Message: New timetable is out. | Cost: GHS 0.00
SENT [SMS] To: 0271234567 | Message: Dear students, the Faculty of ... | Cost: GHS 0.10
FAILED [SMS]: invalid recipient (12345)
FAILED [Push]: invalid recipient (tok_123)

Total cost of valid notifications: GHS 0.15

--- Scheduling for 2026-12-25 08:00 ---
SMS to 0241234567 scheduled for 2026-12-25 08:00
Email to ama@st.ug.edu.gh scheduled for 2026-12-25 08:00
SMS to 0271234567 scheduled for 2026-12-25 08:00
```

### Trying new Notification(...)

I added this line to `main` in `NotificationTest`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
NotificationTest.java:15: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

**Explanation:** `Notification` is declared with the word `abstract`, and an abstract class cannot be used to make objects directly. It has methods with no body (`getChannel()`, `isValidRecipient()` and `getCost()`), so a plain `Notification` object would not know how to do those things. Only a real kind of notification, such as `SmsNotification`, which fills in those methods, can be created. After the experiment I removed the line again, so the submitted code compiles.

### Why Notification is an abstract class and Schedulable is an interface

**Notification is an abstract class** because the notification types share real things: the `recipient` and `message` fields, the constructor, the getters, and the finished `send()` method that works the same way for every channel. An abstract class can hold all of that shared code and data, and still force each subclass to write the parts that differ (`getChannel()`, `isValidRecipient()` and `getCost()`). The classes are also closely related, because an SMS, an email and a push *is a* notification.

**Schedulable is an interface** because being schedulable is only an *ability*, not a kind of thing. It has no data and no shared code, only the promise `schedule(String dateTime)`. A class can extend only one parent class, but it can implement as many interfaces as it needs. So `SmsNotification` and `EmailNotification` can extend `Notification` and also implement `Schedulable`, while `PushNotification` extends `Notification` and simply leaves `Schedulable` out. `NotificationService` can then use `instanceof Schedulable` to find the notifications that can be scheduled.

