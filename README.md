#Jethro Adjei-Anim
##22484154
###https://github.com/jAnaaK-1/dcit201-assignment1-java--22484154-.git

####Q1. Encapsulation
No setBalance() prevents unauthorized changes to the wallet balance. All changes must go through controlled methods like deposit(), withdraw() and transfer().No getPin() protects the user's confidential PIN from being accessed by other classes.If balance were public anyone could change the balance directly, add money without depositing, or set it to a negative value.

Code Output:

--- VALID DEPOSITS ---
Deposit successful: GHS 1000.0
Deposit successful: GHS 6500.0

--- INVALID DEPOSITS ---
Deposit failed: Amount must be greater than 0.
Deposit failed: Amount must be greater than 0.

--- WRONG PIN WITHDRAWAL ---
Withdrawal failed: Incorrect PIN.

--- SUCCESSFUL WITHDRAWAL ---
Withdrawal successful: GHS 250.0

--- WALLET TRANSFER ---
Withdrawal successful: GHS 100.0
Deposit successful: GHS 100.0
Transfer successful: GHS 100.0

--- INSUFFICIENT BALANCE ---
Withdrawal failed: Insufficient balance.

--- DAILY LIMIT TEST ---
Withdrawal failed: Daily limit exceeded.

--- PIN CHANGE ---
PIN changed successfully.

--- INVALID PHONE NUMBER ---
Invalid phone number caught: Phone number must be 10 digits and start with 0.

--- FINAL WALLET DETAILS ---
Ernest Ofosu (050****343): GHS 900.00
Jethro Ampofo (055****345): GHS 6350.00



#####Q2.Inheritance

Vehicle heirachy diagram
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

Compilation error
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Explanation
Vehicle declares the method as public final String getRegistrationNumber(). A final method is still inherited, so you can call it on a Taxi, but no subclass can replace it. Java rejects the attempt when compiling, before the program runs.This makes sense here because a registration number identifies a vehicle. final guarantees that every vehicle type, including VipBus further down the hierarchy, reports the number stored in Vehicle.Removing @Override wouldn't help, since the error comes from final. To get your program compiling again, delete the added method(make this short)

Code Output: 
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-4321-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-8765-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00


######Q3.Polymorphism

Compile-time polymorphism: the two overloaded calculateBonus methods in Payroll. The compiler picks one based on the arguments.
Run-time polymorphism: subclasses override getRole() and calculatePay(). Java picks the version while the program runs.
Correct roles: Employee[] only sets the reference type. Each object keeps its actual class, so Java calls that class's getRole().


Code Output:
Staff ID: S001|Name: Ama Mensah|Role: Salaried|Salary: 0.0
Staff ID: H002|Name: Kofi Boateng|Role: Hourly|Salary: 3650.0
Staff ID: C003|Name: Esi Owusu|Role: Commission|Salary: 2500.0
Staff ID: I004|Name: Yaw Darko|Role: Intern|Salary: 0.0

Total payroll: GHS 6150.00

Bonus for Kofi Boateng (10%): GHS 365.00
Bonus for Kofi Boateng (15%): GHS 547.50

Ama Mensah is on a fixed amount.
Kofi Boateng worked 175.0 hours.
Esi Owusu sold GHS 50000.00.
Yaw Darko is on a fixed amount.

####### Q4.Abstraction

Compiler error:
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error

Notification is declared abstract, so no object can be created from it directly. It has no code for getChannel(), isValidRecipient() or getCost(), so such an object would not know how to carry out send(). We create a subclass such as SmsNotification instead. A Notification variable can still refer to that subclass object. I removed the line so the program compiles.


All notifications share data (recipient and message) and behaviour (the getters and send()). An abstract class can hold these fields, set them in a constructor and write send() once. Making send() final stops subclasses from changing its steps. The parts that differ between channels are left abstract, so each concrete subclass must supply them.

Being schedulable is an ability that only some notifications have. SMS and email have it, but push does not. An interface describes what a class can do without giving it shared data. A class can extend only one class but can implement interfaces as well, so SmsNotification extends Notification and also implements Schedulable. If schedule() were in Notification, PushNotification would be forced to have it too.


Code Output:
SMS to 0241234567: Lectures resume on Monday. (Cost: GHS 0.05)
Email to ama@st.ug.edu.gh: Your exam timetable is now ava... (Cost: GHS 0.00)
Push to tok_abc12345: Fees deadline is Friday. (Cost: GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0201234567: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (Cost: GHS 0.10)

Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0201234567 scheduled for 2027-01-11 08:00