//Jethro Adjei-Anim 22484154 q1
public class WalletTest{

    public static void main(String[] args) {

        
        MoMoWallet wallet1 = new MoMoWallet("Ernest Ofosu", "0502778343", "1412");
        MoMoWallet wallet2 = new MoMoWallet("Jethro Ampofo", "0558762345", "8877");

        // Valid deposits 
        System.out.println("\n--- VALID DEPOSITS ---");
        wallet1.deposit(1000);
        wallet2.deposit(6500);

        // Invalid deposits
        System.out.println("\n--- INVALID DEPOSITS ---");
        wallet1.deposit(-72);
        wallet2.deposit(0);

        // Withdrawal with wrong PIN
        System.out.println("\n--- WRONG PIN WITHDRAWAL ---");
        wallet1.withdraw(200, "4567");

        // Successful withdrawal
        System.out.println("\n--- SUCCESSFUL WITHDRAWAL ---");
        wallet2.withdraw(250, "8877");

        // Transfer between wallets
        System.out.println("\n--- WALLET TRANSFER ---");
        wallet1.transfer(wallet2, 100, "1412");

        // Withdrawal larger than balance
        System.out.println("\n--- INSUFFICIENT BALANCE ---");
        wallet1.withdraw(1001, "1412");

        // Withdrawal that breaks daily limit
        System.out.println("\n--- DAILY LIMIT TEST ---");
        wallet2.withdraw(5001, "8877");

        // PIN change
        System.out.println("\n--- PIN CHANGE ---");
        wallet1.changePin("1412", "4192");

        // Invalid phone number being caught
        System.out.println("\n--- INVALID PHONE NUMBER ---");

        try {
            MoMoWallet wallet3 = new MoMoWallet("Kwame Fosu", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "+ e.getMessage());
        }

        // Print both wallets
        System.out.println("\n--- FINAL WALLET DETAILS ---");
 
        System.out.println(wallet1.toString());
        System.out.println(wallet2.toString());
    }
}
