# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Asante Cynthia
**Student ID:** 22480266
**Repository:** https://github.com/Cynthia023/dcit201-assignment1-java-22480266

Needs JDK 17 or newer (Q3 and Q4 use pattern matching with `instanceof`). There are no package statements, and each question compiles and runs on its own.

## Question 1: Encapsulation (Mobile Money Wallet)

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```

### Deposits
  Efua deposits 2200: true
  Efua deposits 0: false
  Efua deposits -40: false

### Withdrawals
  Efua withdraws 100 with PIN 0000: false
  Efua withdraws 300 with PIN 1928: true
  Efua withdraws 0: false

### Transfers
  Efua sends 400 to Yaw: true
  Efua sends 10 to herself: false
  Efua sends 10 to null: false
  Yaw withdraws 1000 (he has 400): false

### Daily limit of GHS 5000
  Efua has withdrawn 700 today and has GHS 9000.0
  Efua withdraws 4400 (total 5100): false
  Efua withdraws 4300 (total exactly 5000): true
  Efua withdraws 1 more: false
  Efua transfers 50 to Yaw (counts towards the limit): false

### PIN change
  Wrong old PIN: false
  New PIN has 3 digits: false
  New PIN has a letter: false
  Change to 2468: true

### Invalid wallets
  Caught: Phone number must be 10 digits starting with 0
  Caught: Phone number must be 10 digits starting with 0
  Caught: PIN must be exactly 4 digits

### Final wallets
  Efua Boakye (024****877): GHS 4700.00 | transactions: 5
  Yaw Nketia (050****455): GHS 400.00 | transactions: 1
```

### In your README

**Why there is no `setBalance()`.** A wallet's balance is its money. If there were a setter, any code could change the balance to any value without a deposit, and the rules in `deposit`, `withdraw` and `transfer` (valid amount, correct PIN, enough money, daily limit, transaction count) could be skipped. By having no setter, I make sure the balance can only change through methods that check those rules.

**Why there is no `getPin()`.** The PIN is private information, and the wallet is the only one that needs to know it. It checks a typed PIN against the stored one inside the class. A getter would hand the secret to any code that asks.

**What could go wrong if `balance` were public.** Any other class could write `wallet.balance = 100000;` or a negative value directly. None of the validation would run and the transaction count would not change, so the wallet's data would be unreliable. A private field makes the checked methods the only way in.

## Question 2: Inheritance (Transport Fares)

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GG-5120-24 | Capacity: 14 | Route: Adenta - Madina
    Fare for 20.0 km: GHS 18.20
Reg: GE-3377-23 | Capacity: 4 | A/C: Yes
    Fare for 20.0 km: GHS 46.80
Reg: GE-3378-23 | Capacity: 4 | A/C: No
    Fare for 20.0 km: GHS 39.00
Reg: BA-4102-22 | Capacity: 52 | Company: Intercity STC
    Fare for 20.0 km: GHS 80.00
Reg: GW-2299-25 | Capacity: 30 | Company: Neoplan Royal | Wi-Fi: Yes
    Fare for 20.0 km: GHS 180.00
Registration of vehicle 4: GW-2299-25
Capacity of the taxi: 4
```

### In your README

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

When I tried to override `getRegistrationNumber()` in `Taxi`, the compiler gave this error:

```
Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A `final` method can be inherited and called, but a subclass is not allowed to override it, so the compiler rejects `Taxi`'s version. This makes sure the registration number is always returned the same way. I took the test method out again afterwards.

## Question 3: Polymorphism (Staff Payroll)

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
PAYROLL
[C401] Kojo Appiah, Salaried, GHS 4300.00
[C402] Mariam Salifu, Hourly, GHS 3486.00
[C403] Joseph Tagoe, Commission, GHS 3295.00
[C404] Gifty Ankrah, Intern, GHS 1200.00

Total payroll: GHS 12281.00
Kojo Appiah bonus at the default rate: GHS 430.00
Kojo Appiah bonus at 20%: GHS 860.00

Kojo Appiah is on a fixed amount
Mariam Salifu worked 164.0 hours
Joseph Tagoe sold GHS 31000.00
Gifty Ankrah is on a fixed amount

[C405] Kweku Sam, Hourly, GHS 1890.00
[C406] Abla Dei, Hourly, GHS 3360.00
```

### In your README

**Compile-time polymorphism.** The two `calculateBonus` methods in `Payroll` are overloaded (same name, different parameters). The compiler picks the right one from the arguments in the call, before the program runs.

**Run-time polymorphism.** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. When `toString()` and `totalPayroll()` call them through an `Employee` reference, Java chooses the version while the program runs, based on the actual object.

**Why each employee prints the correct role even though the array is `Employee[]`.** The type `Employee[]` only decides which methods may be called. When `getRole()` runs, Java looks at the real object in that slot and uses its class's method, so the `Intern` object returns "Intern" and the `HourlyEmployee` object returns "Hourly". This is called dynamic dispatch.

## Question 4: Abstraction (Student Notification Service)

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
Characters in the long SMS: 224

SENDING
SENT (SMS) to 0244000111: Library closes at 12 on Friday... [GHS 0.05]
SENT (SMS) to 0501234567: Please note that the library w... [GHS 0.10]
NOT SENT (SMS): invalid recipient 1244000111
SENT (Email) to library@ug.edu.gh: Return your books before Frida... [GHS 0.00]
NOT SENT (Email): invalid recipient library@ugedugh
SENT (Push) to tok_Qw3rTy7uIo90: Library closes early on Friday... [GHS 0.00]
NOT SENT (Push): invalid recipient device_99
Total cost of valid notifications: GHS 0.15

SCHEDULING
SMS to 0244000111 queued for 2026-12-30 06:15
SMS to 0501234567 queued for 2026-12-30 06:15
Email to library@ug.edu.gh queued for 2026-12-30 06:15
```

### In your README

I wrote `new Notification("0244000111", "hi")` in `main`, and the compiler said:

```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0244000111", "hi");
                         ^
1 error
```

`Notification` is an abstract class. It contains abstract methods that have no body, so it is not complete and Java will not create objects from it. Only a concrete subclass such as `SmsNotification` can be created.

**Why `Notification` is an abstract class and `Schedulable` is an interface.** Every notification has the same kind of data (a recipient and a message) and the same sending process, so a shared parent class is the natural place for that code. Being schedulable is only an ability that some notifications have, and an interface is meant for exactly that. A class can extend only one parent but can implement many interfaces, so SMS and Email can add `Schedulable` and Push can leave it out.

## Use of AI tools
NO AI tool was used
