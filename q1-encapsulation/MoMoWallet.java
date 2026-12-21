// Name: Mohammed Ayisha Kaa-Imabo
// Student ID: 22464140
// Question 1: Encapsulation (Mobile Money Wallet)

public class MoMoWallet {

    // The most a person can withdraw in one day (in GHS)
    public static final double DAILY_LIMIT = 5000.0;

    // All fields are private, so other classes cannot touch them directly
    private String ownerName;
    private final String phoneNumber;   // final: the phone number never changes
    private String pin;
    private double balance;
    private double withdrawnToday;      // how much has been withdrawn today
    private int transactionCount;       // number of successful transactions

    // Constructor: creates a new wallet.
    // It throws an IllegalArgumentException if the phone number or PIN is not valid.
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException(
                    "Phone number must be 10 digits and start with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;            // every new wallet starts with 0
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // Adds money to the wallet.
    // Returns false (and changes nothing) if the amount is 0 or less.
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount++;
        return true;
    }

    // Takes money out of the wallet.
    // It fails (returns false and changes nothing) if:
    //   - the PIN is wrong
    //   - the amount is 0 or less
    //   - the amount is more than the balance
    //   - the withdrawal would take withdrawnToday above DAILY_LIMIT
    public boolean withdraw(double amount, String pin) {
        if (!isCorrectPin(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    // Checks if the PIN typed in matches the wallet's real PIN.
    // enteredPin is what the person typed; this.pin is the real PIN stored in the wallet.
    private boolean isCorrectPin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    // Checks that the phone number is 10 digits and starts with 0.
    // It is private because only this class needs it.
    // It is static because it does not use any field of the wallet.
    private static boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        if (phone.length() != 10) {
            return false;
        }
        if (phone.charAt(0) != '0') {
            return false;
        }
        // Check every character is a digit
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // Checks that the PIN is exactly 4 digits.
    private static boolean isValidPin(String pin) {
        if (pin == null) {
            return false;
        }
        if (pin.length() != 4) {
            return false;
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}