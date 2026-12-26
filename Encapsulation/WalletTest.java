public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kojo Asante", "0557654321", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(7000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal larger than balance: " + wallet1.withdraw(6000, "1234"));

        // 7. Withdrawal that breaks daily limit
        System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(4000, "1234"));

        // 8. Change PIN
        System.out.println("PIN change: " + wallet1.changePin("1234", "4321"));

        // 9. Invalid phone number
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Kofi Mensah", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        // Print both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");
        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 transactions: " + wallet2.getTransactionCount());
    }
}
