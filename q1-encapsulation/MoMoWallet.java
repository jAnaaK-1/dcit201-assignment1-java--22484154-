//Jethro Adjei-Anim 22484154 q1
public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        
         if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
    }

    
    public boolean deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit failed: Amount must be greater than 0.");
            return false;
        }
        balance += amount;
        transactionCount++;
        System.out.println("Deposit successful: GHS " + amount);
        return true;
    }

    public boolean withdraw(double amount, String pin) {

        if (pin == null || !this.pin.equals(pin)) {
            System.out.println("Withdrawal failed: Incorrect PIN.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Invalid amount.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient balance.");
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Withdrawal failed: Daily limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        System.out.println("Withdrawal successful: GHS " + amount);
        return true;

    }

    // 5. Transfer method
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null) {
            System.out.println("Transfer failed: Receiver does not exist.");
            return false;
        }
        if (to == this) {
            System.out.println("Transfer failed: Cannot transfer to same wallet.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Transfer failed: Invalid amount.");
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        if (!to.deposit(amount)) {

            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }

        System.out.println("Transfer successful: GHS " + amount);
        return true;

    }

    // 6. Change PIN method
    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            System.out.println("PIN change failed: Incorrect old PIN.");
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("PIN change failed: New PIN must be 4 digits.");
            return false;
        }

        this.pin = newPin;
        System.out.println("PIN changed successfully.");
        return true;
    }

    
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }


    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",ownerName,getMaskedPhone(),balance);
    }
    
}

