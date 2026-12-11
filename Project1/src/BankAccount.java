import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BankAccount implements Serializable {

    private String Username;
    private String Password;
    private int Accountnumber;
    private long Balance;
    private boolean hasLoan;
    private int remainingInstallments;
    private long remainingLoanAmount;
    private List<String> transactionHistory;


    public BankAccount(String username, String password, int accountnumber) {
        this.Username = username;
        this.Password = password;
        this.Accountnumber = accountnumber;
        this.Balance = 10000;
        this.hasLoan = false;
        this.remainingInstallments = 0;
        this.remainingLoanAmount = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public String getUsername() {
        return this.Username;
    }

    public void setUsername(String Username) {
        this.Username = Username;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public boolean checkPassword(String Password) {
        return this.Password.equals(Password);
    }

    public int getAccountnumber() {
        return this.Accountnumber;
    }

    public void setAccountnumber(String accountnumber) {
        this.Accountnumber = Integer.parseInt(accountnumber);
    }

    public long getBalance() {
        return this.Balance;
    }

    public long setBalance(long balance) {
        this.Balance = balance;
        return balance;
    }

    public void deposit(double amount) {
        Balance += amount;
    }

    public void withdraw(long amount) {
        Balance -= amount;
    }


    public boolean hasLoan() {
        return this.hasLoan;
    }

    public void setHasLoan(boolean hasLoan) {
        this.hasLoan = hasLoan;
    }

    public int getRemainingInstallments() {
        return this.remainingInstallments;
    }

    public void setRemainingInstallments(int remainingInstallments) {
        this.remainingInstallments = remainingInstallments;
    }

    public long getRemainingLoanAmount() {
        return this.remainingLoanAmount;
    }

    public void setRemainingLoanAmount(long remainingLoanAmount) {
        this.remainingLoanAmount = remainingLoanAmount;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }

    public void addTransaction(String transaction) {
        transactionHistory.add(transaction);
    }

}

