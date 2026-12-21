// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0271234567", "4321");
        System.out.println("--- Wallets created ---");
        System.out.println(ama);
        System.out.println(kofi);

        // 1. A valid and an invalid deposit
        System.out.println();
        System.out.println("--- Deposits ---");
        System.out.println("Ama deposits 8000 (valid): " + ama.deposit(8000));
        System.out.println("Ama deposits -100 (invalid): " + ama.deposit(-100));
        System.out.println("Ama deposits 0 (invalid): " + ama.deposit(0));

        // 2. A withdrawal with a wrong PIN
        System.out.println();
        System.out.println("--- Withdrawals ---");
        System.out.println("Ama withdraws 500 with wrong PIN: " + ama.withdraw(500, "9999"));

        // 3. A successful withdrawal
        System.out.println("Ama withdraws 1000 with right PIN: " + ama.withdraw(1000, "1234"));
        System.out.println("Ama's balance is now: " + ama.getBalance());

        // 4. A transfer between the wallets
        System.out.println();
        System.out.println("--- Transfers ---");
        System.out.println("Ama transfers 2000 to Kofi: " + ama.transfer(kofi, 2000, "1234"));
        System.out.println("Ama's balance is now: " + ama.getBalance());
        System.out.println("Kofi's balance is now: " + kofi.getBalance());
        System.out.println("Ama transfers to nobody (null): " + ama.transfer(null, 100, "1234"));
        System.out.println("Ama transfers to herself: " + ama.transfer(ama, 100, "1234"));

        // 5. A withdrawal larger than the balance
        System.out.println();
        System.out.println("--- Rules that should fail ---");
        System.out.println("Kofi has " + kofi.getBalance() + " and tries to withdraw 3000: "
                + kofi.withdraw(3000, "4321"));

        // 6. A withdrawal that breaks the daily limit
        // Ama has withdrawn 1000 and transferred 2000, so 3000 is used up today.
        // Her balance is 5000, so 2500 is not too much, but 3000 + 2500 is over 5000.
        System.out.println("Ama has " + ama.getBalance() + " but tries to withdraw 2500 "
                + "(3000 already used, limit is " + MoMoWallet.DAILY_LIMIT + "): "
                + ama.withdraw(2500, "1234"));

        // 7. A PIN change
        System.out.println();
        System.out.println("--- PIN change ---");
        System.out.println("Kofi changes PIN with wrong old PIN: " + kofi.changePin("0000", "8765"));
        System.out.println("Kofi changes PIN to a 2 digit PIN: " + kofi.changePin("4321", "87"));
        System.out.println("Kofi changes PIN correctly: " + kofi.changePin("4321", "8765"));
        System.out.println("Kofi withdraws 100 with the old PIN: " + kofi.withdraw(100, "4321"));
        System.out.println("Kofi withdraws 100 with the new PIN: " + kofi.withdraw(100, "8765"));

        // 8. An invalid phone number (and an invalid PIN) being caught
        System.out.println();
        System.out.println("--- Invalid wallets ---");
        try {
            MoMoWallet bad = new MoMoWallet("Yaw Asare", "12345", "1234");
            System.out.println("This line should not print: " + bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught bad phone number: " + e.getMessage());
        }
        try {
            MoMoWallet bad = new MoMoWallet("Yaw Asare", "0201234567", "12a4");
            System.out.println("This line should not print: " + bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught bad PIN: " + e.getMessage());
        }

        // Print both wallets at the end
        System.out.println();
        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}