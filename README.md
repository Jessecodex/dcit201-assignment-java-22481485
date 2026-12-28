# DCIT 201 Assignment 1

**Name:** Gyimah Jesse Kofi
**Student ID:** 22481485
**Repository:** https://github.com/YOUR-USERNAME/dcit201-assignment1-java-22481485

## How to run
Open a question folder, then run:

| Folder | Commands |
|---|---|
| q1-encapsulation | `javac *.java` then `java WalletTest` |
| q2-inheritance | `javac *.java` then `java VehicleTest` |
| q3-polymorphism | `javac *.java` then `java PayrollTest` |
| q4-abstraction | `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation
```
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to self: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4500): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama transactions: 4
Kofi transactions: 1
Ama Mensah (024****567): GHS 9190.00
Kofi Boateng (020****543): GHS 300.00
```
There is no `setBalance()` because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no `getPin()` because the PIN is secret; the class only needs to compare it. If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance
```
Reg: GR-1000-24 | Capacity: 5
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2222-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-3333-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
Compiler error when overriding `getRegistrationNumber()` in Taxi:
```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```
The method is declared `final` in Vehicle, so no subclass may override it. This guarantees every vehicle reports the registration number it was created with.

## Question 3: Polymorphism
```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Arthur | Commission | GHS 2500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 20000.00
Kwame Addo is on a fixed amount
```
Compile-time polymorphism is the overloading of `calculateBonus`: the compiler picks a version from the arguments. Run-time polymorphism is the overriding of `calculatePay()` and `getRole()`, used by `toString()` and `totalPayroll()`.

Each employee prints the correct role although the array type is `Employee[]` because Java chooses an overridden method using the actual object's class at run time (dynamic dispatch), not the type of the variable.

## Question 4: Abstraction
```
SMS to 0241234567: Lectures start Monday. (GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
Email to student@st.ug.edu.gh: Your assignment one has been p... (GHS 0.00)
FAILED: invalid Email recipient student.ug@edu
Push to tok_abc12345: Lab is open. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```
Compiler error for `new Notification(...)`:
```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification x = new Notification("a", "b");
                         ^
1 error
```
`Notification` is abstract: it has methods with no body, so an object of it would be incomplete. It is an abstract class because all channels share fields, a constructor and the `send()` method. `Schedulable` is an interface because it is only an ability that some notifications have (SMS and email, but not push), and it holds no shared data.

## AI use
I used Claude (an AI tool by Anthropic) to write the code for all four questions, the test programs and the draft answers in this README.
