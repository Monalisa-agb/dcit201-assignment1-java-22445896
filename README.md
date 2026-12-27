# DCIT 201 Assignment 1 (Java)

Name: Monalisa Akosua Mankosah Asamoah
Student ID: 22445896
Repository: https://github.com/Monalisa-agb/dcit201-assignment1-java-22445896
## Question 1: Encapsulation

How to run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Withdraw more than balance: false
Withdraw over daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Withdraw with old PIN: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
Ama's transactions: 3
Kofi's transactions: 1
```

In your README:

There is no setBalance() because the balance must only change through deposit(), withdraw() and transfer(), which check the rules. A setter would let any code set any amount and skip those checks. There is no getPin() because the PIN is secret: the class only checks a PIN that is given to it and never hands it out. If balance were public, any class could write wallet.balance = 1000000 or make it negative, skipping the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance

How to run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 35 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

In your README:

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

Compiler error when Taxi overrides getRegistrationNumber():

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared final in Vehicle, and a final method cannot be overridden. This stops a subclass from changing how a vehicle reports its registration number.

## Question 3: Polymorphism

How to run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
E001 | Abena Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 4375.00
E003 | Efua Asante | Commission | GHS 3500.00
E004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 13075.00
Default bonus for Abena Owusu: GHS 400.00
15% bonus for Abena Owusu: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Addo is on a fixed amount
```

In your README:

Compile-time polymorphism: the two calculateBonus methods in Payroll are overloaded. The compiler picks one from the number and types of the arguments.

Run-time polymorphism: the subclasses override calculatePay() and getRole(). In toString() and totalPayroll(), Java picks the method while the program runs.

The array type Employee[] only limits which methods we may call. Each element still refers to an object of its own class (for example an Intern), and Java runs that object's version of getRole().

## Question 4: Abstraction

How to run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lecture moved to 2pm. (cost GHS 0.05)
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
Push to tok_abc12345: Library closes at 6pm today. (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

In your README:

Compiler error from new Notification("x", "y"):

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

Notification is abstract: it has methods with no body, so an object of it would be incomplete. Only its subclasses can be created.

Notification is an abstract class because all notifications share fields, a constructor, getters and the send() method. Schedulable is an interface because it only describes an ability that some channels have. A class can extend one class but can also implement interfaces, so SMS and email can be schedulable while push is not.

## AI tool statement

I used Claude (an AI tool by Anthropic). It guided me to write the Java code, the test programs and the draft answers in this README. It also guided me through my use in VScode. I ran the programs,committed and pushed to git myself.
