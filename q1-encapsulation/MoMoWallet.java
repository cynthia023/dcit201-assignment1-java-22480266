// Name: Asante Cynthia | Student ID: 22480266 | Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    // One place that decides whether a withdrawal is allowed
    private boolean withdrawalAllowed(double amount, String enteredPin) {
        if (enteredPin == null || !enteredPin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        return (withdrawnToday + amount) <= DAILY_LIMIT;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!withdrawalAllowed(amount, pin)) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) {
            return false;
        }
        if (to == this) {
            return false;
        }
        if (withdraw(amount, pin)) {
            return to.deposit(amount);
        }
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        boolean oldIsRight = oldPin != null && oldPin.equals(this.pin);
        boolean newIsValid = newPin != null && newPin.matches("[0-9]{4}");
        if (oldIsRight && newIsValid) {
            this.pin = newPin;
            return true;
        }
        return false;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
