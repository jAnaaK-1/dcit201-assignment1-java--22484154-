Jethro Adjei-Anim
22484154
https://github.com/jAnaaK-1/dcit201-assignment1-java--22484154-.git

Q1. Encapsulation
No setBalance() prevents unauthorized changes to the wallet balance. All changes must go through controlled methods like deposit(), withdraw() and transfer().No getPin() protects the user's confidential PIN from being accessed by other classes.If balance were public anyone could change the balance directly, add money without depositing, or set it to a negative value.

Q2.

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
