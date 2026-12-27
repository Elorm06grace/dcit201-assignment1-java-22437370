# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Priscilla Adzoa Yeboah
**Student ID:** 22437370
**Repository:** https://github.com/Elorm06grace/dcit201-assignment1-java-22437370

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit: true
Invalid deposit: false
Withdraw with wrong PIN: false
Successful withdrawal: true
Transfer to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN with wrong old PIN: false
Change PIN with bad new PIN: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 3
Ama Mensah (024****567): GHS 8500.00
Kofi Boateng (020****321): GHS 1000.00
```

### Answer

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules first. With a setter, any code could set the balance to any value. There is no getPin() because the PIN is secret, and the class only needs to check a PIN that is typed in. If balance were public, code could give itself money, make the balance negative, skip the PIN and daily limit checks, and change money without it being counted as a transaction.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answer

Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error after trying to override getRegistrationNumber() in Taxi:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared final in Vehicle, so no subclass is allowed to override it. This keeps the way the registration number is returned the same for every vehicle. I removed the override afterwards so the code compiles.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Abena Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 2000.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 10700.00
Default bonus: GHS 400.00
15 percent bonus: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 10000.00
Kwame Ofori is on a fixed amount
```

### Answer

Compile-time polymorphism is the two overloaded calculateBonus methods in Payroll. Java chooses between them from the arguments when the code is compiled.

Run-time polymorphism is the overriding of calculatePay() and getRole() in the subclasses, used when toString() and totalPayroll() call them.

Each employee prints the correct role although the array type is Employee[] because Java uses dynamic method dispatch. The method that runs depends on the actual object in memory, not on the type of the variable that refers to it.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your registration has been app... (GHS 0.00)
Push to tok_abc123456: New notice posted. (GHS 0.00)
FAILED: invalid SMS recipient 12345
SMS to 0207654321: Reminder. Reminder. Reminder. ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-10 09:00
SMS to 0207654321 scheduled for 2027-01-10 09:00
```

### Answer

Compiler error after trying new Notification("a", "b") in main:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract, so it cannot be instantiated. It has methods with no body, and only a subclass can supply them. I removed the line afterwards.

Notification is an abstract class because all channels share fields, a constructor, getters and the send() method. Schedulable is an interface because it only describes an ability that some notifications have (SMS and email) and others do not (push). A class can extend only one class but can implement interfaces as well.

## Use of AI

## Use of AI

I used Claude, an AI tool, for this assignment. Claude wrote the Java code, drafted the README answers and guided me through VS Code and GitHub. The compiler error messages shown here came from Claude's testing. I ran all four test programs on my own laptop, then committed and pushed the work to GitHub.