# DCIT 201 Assignment 1 – Java OOP

## Student Information
- Name: Daniel Ohene Bampo
- Student ID: 22482933
- Repository: https://github.com/bampodaniel4-bot/dcit201-assignment1-java-22482933

## Question 1: Encapsulation – Mobile Money Wallet

### Files
- MoMoWallet.java
- WalletTest.java

### How to Run
javac MoMoWallet.java WalletTest.java
java WalletTest

### Output
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal larger than balance: false
Withdrawal exceeding daily limit: false
PIN change: true
Ama Mensah: GHS 5500.00
Kojo Asante: GHS 500.00

### Explanation
Encapsulation protects data by making fields private and allowing controlled access through methods. This prevents unauthorized changes to wallet information.

## Question 2: Inheritance – Transport Fares

### Files
- Vehicle.java
- Trotro.java
- Taxi.java
- IntercityBus.java
- VipBus.java
- VehicleTest.java

### How to Run
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest

### Output
Trotro fare: GHS 21.00
Taxi fare: GHS 48.00
Intercity Bus fare: GHS 50.00
VIP Bus fare: GHS 90.00

### Explanation
Inheritance allows subclasses to reuse fields and methods from a parent class. Trotro, Taxi, IntercityBus and VipBus inherit common properties and behaviour from Vehicle.

## Question 3: Polymorphism – Staff Payroll

### Files
- Employee.java
- HourlyEmployee.java
- CommissionEmployee.java
- Intern.java
- Payroll.java
- PayrollTest.java

### How to Run
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest

### Output
Daniel Mensah: GHS 5000.00
Ama Asante: GHS 4375.00
Kojo Boateng: GHS 2500.00
Akosua Owusu: GHS 1200.00

Total Payroll: GHS 13075.00
10% Bonus: GHS 250.00
15% Bonus: GHS 375.00

### Explanation
Polymorphism allows objects of different subclasses to be treated as Employee objects while providing their own implementations of methods such as calculatePay().

## Question 4: Abstraction – Student Notification Service

### Files
- Notification.java
- Schedulable.java
- SmsNotification.java
- EmailNotification.java
- PushNotification.java
- NotificationService.java
- NotificationTest.java

### How to Run
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest

### Output
SMS cost: GHS 0.05
Email cost: GHS 0.00
Push cost: GHS 0.00
Invalid recipient rejected.
Long SMS cost: GHS 0.10

Total cost: GHS 0.15

### Abstract Class Test
Compiler error:
Notification is abstract; cannot be instantiated

Explanation:
An abstract class cannot be instantiated directly. It must be extended by a concrete subclass that implements its abstract methods.

### Abstract Class vs Interface
An abstract class can contain instance fields, constructors, concrete methods and abstract methods. An interface defines a contract that implementing classes must follow. A class can extend only one class but can implement multiple interfaces.

## AI Usage Statement
AI tools were used to assist with understanding Java concepts, debugging errors and reviewing the assignment. The code was tested and executed by the student.