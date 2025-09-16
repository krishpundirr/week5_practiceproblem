public class SecureBankAccount {
    private final String accountNumber;
    private double balance;
    private int pin;
    private boolean isLocked;
    private int failedAttempts;

    private static final int MAX_FAILED_ATTEMPTS = 3;
    private static final double MIN_BALANCE = 0.0;

    public SecureBankAccount(String accNo, double initialBalance) {
        this.accountNumber = accNo;
        this.balance = initialBalance >= MIN_BALANCE ? initialBalance : MIN_BALANCE;
        this.pin = 0;
        this.isLocked = false;
        this.failedAttempts = 0;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return isLocked ? 0 : balance; }
    public boolean isAccountLocked() { return isLocked; }

    public boolean setPin(int oldPin, int newPin) {
        if (this.pin == oldPin) { this.pin = newPin; return true; }
        return false;
    }

    public boolean validatePin(int enteredPin) {
        if (isLocked) return false;
        if (enteredPin == pin) { resetFailedAttempts(); return true; }
        incrementFailedAttempts(); return false;
    }

    public void deposit(double amount, int pin) {
        if (validatePin(pin)) balance += amount;
    }

    public void withdraw(double amount, int pin) {
        if (validatePin(pin) && balance >= amount) balance -= amount;
    }

    private void lockAccount() { isLocked = true; }
    private void resetFailedAttempts() { failedAttempts = 0; }
    private void incrementFailedAttempts() {
        failedAttempts++;
        if (failedAttempts >= MAX_FAILED_ATTEMPTS) lockAccount();
    }

    public static void main(String[] args) {
        SecureBankAccount acc = new SecureBankAccount("A001",500);
        acc.setPin(0,1234);
        acc.deposit(200,1234);
        System.out.println("Balance: "+acc.getBalance());
        acc.withdraw(100,1234);
        System.out.println("Balance: "+acc.getBalance());
    }
}