import com.google.gson.Gson;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    Scanner input = new Scanner(System.in);
    static List<BankAccount> Users = new ArrayList<>();

    public static void main(String[] args) {
        new Main();
    }

    Main() {
        loadUsers();
        //منوی اصلی که بعد از هربار فراخوانی new main به اینجا برمیگردد.
        System.out.println("\033[0;33m" + " __    __     _                            _          _                 _                                      _   \n" +
                "/ / /\\ \\ \\___| | ___ ___  _ __ ___   ___  | |_ ___   | |__   __ _ _ __ | | __   __ _  ___ ___ ___  _   _ _ __ | |_ \n" +
                "\\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\ | __/ _ \\  | '_ \\ / _` | '_ \\| |/ /  / _` |/ __/ __/ _ \\| | | | '_ \\| __|\n" +
                " \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || (_) | | |_) | (_| | | | |   <  | (_| | (_| (_| (_) | |_| | | | | |_ \n" +
                "  \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \\__\\___/  |_.__/ \\__,_|_| |_|_|\\_\\  \\__,_|\\___\\___\\___/ \\__,_|_| |_|\\__|\n" +
                "                                                                                                                   \n1-Create Account\n2-Login\n3-Exit\nEnter an number:");
        int Choice;
        ChoiceLabel:
        while (true) {
            String ChoiceStr = input.next();
            try {
                Choice = Integer.parseInt(ChoiceStr);
                switch (Choice) {
                    case 1:
                        System.out.println("\033[0;37m" + "**********************");
                        CreateAccount();
                        break;
                    case 2:
                        System.out.println("\033[0;37m" + "**********************");
                        Login();
                        break;
                    case 3:
                        System.exit(0);
                        break;
                    default:
                        System.err.println("Invalid entry, Enter again.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid entry, Enter again.");
                continue;
            }
        }
    }

    private void Login() {
        //بررسی شماره حساب که به درستی نوشته شود و شماره حساب وجود دارد یاخیر.
        System.out.println("\033[0;37m" + "Enter your account number:");
        int accountNumber;
        accountNumberLabel:
        while (true) {
            String accountNumberStr = input.next();
            try {
                accountNumber = Integer.parseInt(accountNumberStr);
            } catch (NumberFormatException e) {
                System.err.println("Invalid account number format, Enter again.");
                continue;
            }
            for (BankAccount user : Users) {
                if (user.getAccountnumber() == accountNumber) {
                    break accountNumberLabel;
                }
            }
            System.err.println("Couldn't find any account with this account number, Enter again.");
        }
        System.out.println("\033[0;37m" + "Enter your password:");
        String Password;
        BankAccount LoggedinUserAccount = null;
        PasswordLabel:
        while (true) {
            Password = input.next();
            for (BankAccount user : Users) {
                if (user.getAccountnumber() == accountNumber) {
                    if (user.checkPassword(Password)) {
                        LoggedinUserAccount = user;
                        break PasswordLabel;
                    }
                    System.err.println("Wrong password, Enter again.");
                    continue PasswordLabel;
                }
            }
        }
        System.out.println("\033[0;35m" + "Logged in successfully.");
        System.out.println("\033[0;35m" + "Balance: Toman " + LoggedinUserAccount.getBalance());
        System.out.println("\033[0;37m" + "**********************");

        //بعد از ورود به حساب منوی مدیریت حساب باز میشود.
        System.out.println("\033[0;33m" + " __    __     _                          \n" +
                "/ / /\\ \\ \\___| | ___ ___  _ __ ___   ___ \n" +
                "\\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\\n" +
                " \\  /\\  /  __/ | (_| (_) | | | | | |  __/\n" +
                "  \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|\n" +
                "                                         ");
        int Choice;
        ChoiceLabel:
        while (true) {
            System.out.println("\033[0;33m" + "1-Increasing Stock\n2-Money Transfer\n3-Delete Account\n4-Buy Charge\n5-Report Account\n6-Get Loan\n7-Logout\nEnter an number:");
            String ChoiceStr = input.next();
            try {
                Choice = Integer.parseInt(ChoiceStr);
                switch (Choice) {
                    case 1:
                        System.out.println("\033[0;37m" + "**********************");
                        IncreasingStock(LoggedinUserAccount);
                        break;
                    case 2:
                        System.out.println("\033[0;37m" + "**********************");
                        MoneyTransfer(LoggedinUserAccount);
                        break;
                    case 3:
                        System.out.println("\033[0;37m" + "**********************");
                        DeleteAccount(LoggedinUserAccount);
                        break;
                    case 4:
                        System.out.println("\033[0;37m" + "**********************");
                        BuyCharge(LoggedinUserAccount);
                        break;
                    case 5:
                        System.out.println("\033[0;37m" + "**********************");
                        ReportAccount(LoggedinUserAccount);
                        break;
                    case 6:
                        System.out.println("\033[0;37m" + "**********************");
                        GetLoan(LoggedinUserAccount);
                        break;
                    case 7:
                        System.out.println("\033[0;37m" + "**********************");
                        LoggedinUserAccount = null;
                        new Main();
                    default:
                        System.err.println("Invalid entry, Enter again.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid entry, Enter again.");
                continue;
            }
        }
    }

    //مبالغ پیشنهادی که در متدی جدا قرار گرفته و در متد افزایش موجودی فراخوانی میشود.
    private void displaySuggestedAmounts() {
        System.out.println("\033[0;37m" + "Suggested amounts for increasing balance:");
        System.out.println("\033[0;37m" + "1. 10000 Toman");
        System.out.println("\033[0;37m" + "2. 50000 Toman");
        System.out.println("\033[0;37m" + "3. 100000 Toman");
    }

    private void IncreasingStock(BankAccount loggedinUserAccount) {
        int amount = 0;
        displaySuggestedAmounts();
        System.out.println("\033[0;37m" + "Choose one of the suggested amounts (1, 2, 3) or enter the desired amount:");
        int choice;
        choiceLabel:
        while (true) {
            String choiceStr = input.next();
            try {
                choice = Integer.parseInt(choiceStr);
                switch (choice) {
                    case 1:
                        amount = 10000;
                        break;
                    case 2:
                        amount = 50000;
                        break;
                    case 3:
                        amount = 100000;
                        break;
                    default:
                        amount = choice;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid entry, Enter again.");
                continue;
            }
            if (amount <= 0) {
                System.err.println("Invalid amount, please enter a positive value.");
                continue;
            }
            break;
        }
        loggedinUserAccount.deposit(amount);
        System.out.println("\033[0;35m" + "Balance increased successfully.");
        System.out.println("\033[0;35m" + "New balance: Toman " + loggedinUserAccount.getBalance());

        loggedinUserAccount.addTransaction("Increasing Stock: +" + amount + " Toman");
        saveUsers();
    }

    private void MoneyTransfer(BankAccount loggedInUserAccount) {
        //بررسی شماره حساب مقصد که به شکل درست نوشته شود و وجود داشته باشد.
        int destinationAccount;
        String destinationAccountOwner = null;
        System.out.println("\033[0;37m" + "Enter the destination account number:");
        destinationAccountLabel:
        while (true) {
            String destinationAccountStr = input.next();
            try {
                destinationAccount = Integer.parseInt(destinationAccountStr);
            } catch (NumberFormatException e) {
                System.err.println("Invalid account number format, Enter again.");
                input.nextLine();
                continue;
            }

            for (BankAccount user : Users) {
                if (user.getAccountnumber() == destinationAccount) {
                    destinationAccountOwner = user.getUsername();
                    break destinationAccountLabel;
                }
            }
            System.err.println("Couldn't find any account with this account number, Enter again.");
        }

        System.out.println("\033[0;35m" + "Destination account owner: " + destinationAccountOwner);

        //وارد کردن مقدار مبلغ و بررسی اینکه درست وارد شود و مبلغ بیشتر از موجودی نباشد.
        System.out.println("\033[0;37m" + "Enter the amount of money to transfer:");
        int transferAmount;
        transferAmountLabel:
        while (true) {
            String transferAmountStr = input.next();
            try {
                transferAmount = Integer.parseInt(transferAmountStr);
                if (transferAmount <= 0) {
                    System.err.println("Invalid transfer amount, Enter again.");
                    input.nextLine();
                } else if (transferAmount > loggedInUserAccount.getBalance()) {
                    System.err.println("Insufficient balance for transfer, Enter again.");
                    input.nextLine();
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid entry, Enter again.");
                continue;
            }
        }

        System.out.println("\033[0;37m" + "Enter your password:");
        String Password;
        PasswordLabel:
        while (true) {
            Password = input.next();
            if (loggedInUserAccount.checkPassword(Password)) {
                break PasswordLabel;
            } else {
                System.err.println("Wrong password, Enter again.");
            }
        }

        for (BankAccount user : Users) {
            if (user.getAccountnumber() == destinationAccount) {
                user.deposit(transferAmount);
                user.addTransaction("Received Money Transfer: +" + transferAmount + " Toman from account " + loggedInUserAccount.getAccountnumber());
            }
            if (user.getAccountnumber() == loggedInUserAccount.getAccountnumber()) {
                user.withdraw(transferAmount);
                user.addTransaction("Money Transfer: -" + transferAmount + " Toman to account " + destinationAccount);
            }
        }

        saveUsers();

        System.out.println("\033[0;35m" + "Money transferred successfully.");
        System.out.println("\033[0;35m" + "New balance: Toman " + loggedInUserAccount.getBalance());
    }


    private void DeleteAccount(BankAccount loggedInUserAccount) {
        System.out.println("\033[0;37m" + "Enter your password:");
        String Password;
        PasswordLabel:
        while (true) {
            Password = input.next();
            if (loggedInUserAccount.checkPassword(Password)) {
                break PasswordLabel;
            } else {
                System.err.println("Wrong password, Enter again.");
            }
        }
        //متد remove برای حذف حساب و در اخر هر متد saveUsers فراخوانی میشود تا تغییرات جدید اعمال شود.
        Users.remove(loggedInUserAccount);
        System.out.println("\033[0;35m" + "Account deleted successfully.");
        System.out.println("\033[0;37m" + "**********************");

        saveUsers();
        new Main();
    }

    //مبالغ پیشنهادی که در متدی جدا قرار گرفته و در متد خرید شارژ فراخوانی میشود.
    private void SuggestedAmounts() {
        System.out.println("\033[0;37m" + "Suggested amounts for buying charge:");
        System.out.println("\033[0;37m" + "1. 5000 Toman");
        System.out.println("\033[0;37m" + "2. 10000 Toman");
        System.out.println("\033[0;37m" + "3. 20000 Toman");
    }

    private void BuyCharge(BankAccount loggedInUserAccount) {
        System.out.println("Select your mobile operator:");
        System.out.println("\033[0;33m" + "1. Irancell");
        System.out.println("\033[0;36m" + "2. Hamrah Aval");
        System.out.println("\033[0;35m" + "3. Rightel");

        int operatorChoice;
        while (true) {
            try {
                operatorChoice = Integer.parseInt((input.next()));
                if (operatorChoice >= 1 && operatorChoice <= 3) {
                    break;
                } else {
                    System.err.println("Invalid choice, please select a number between 1 and 3.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input, please enter a valid number.");
            }
        }

        SuggestedAmounts();
        long defaultAmount;
        System.out.println("\033[0;37m" + "Choose one of the suggested amounts (1, 2, 3):");
        int choice;
        while (true) {
            try {
                choice = Integer.parseInt(input.next());
                if (choice >= 1 && choice <= 3) {
                    switch (choice) {
                        case 1:
                            defaultAmount = 5000;
                            break;
                        case 2:
                            defaultAmount = 10000;
                            break;
                        case 3:
                            defaultAmount = 20000;
                            break;
                        default:
                            defaultAmount = 0;
                            break;
                    }
                    if (defaultAmount > loggedInUserAccount.getBalance()) {
                        System.err.println("Insufficient balance for charge, Enter again.");
                        continue;
                    }
                    loggedInUserAccount.withdraw(defaultAmount);
                    loggedInUserAccount.addTransaction("Bought Charge: -" + defaultAmount + " Toman for " + operatorChoice + " operator");

                    saveUsers();
                    //نشان دادن یک عدد 20 رقمی رندوم به عنوان رمز شارژ.
                    Random random = new Random();
                    long rechargeCode = Math.abs(random.nextLong() % 100000000000000000L);
                    System.out.println("\033[0;35m" + "Charge purchased successfully.");
                    System.out.println("\033[0;35m" + "Your recharge code: " + String.format("%020d", rechargeCode));
                    System.out.println("\033[0;35m" + "New balance: Toman " + loggedInUserAccount.getBalance());
                    return;
                } else {
                    System.err.println("Invalid choice, please select a number between 1 and 3.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input, Enter again.");
            }
        }
    }

    //این متد برای گرفتن وام است که اول بررسی میکند وامی کاربر گرفته یا نه.
    private void GetLoan(BankAccount loggedInUserAccount) {
        if (loggedInUserAccount.hasLoan()) {
            if (loggedInUserAccount.getRemainingInstallments() > 0) {
                System.out.println("\033[0;31m" + "You have remaining loan installments.");
                System.out.println("\033[0;31m" + "Please pay your installments before requesting a new loan.");
                payLoanInstallment(loggedInUserAccount);
            } else {
                System.out.println("\033[0;35m" + "Congratulations! You have paid off your loan.");
                loggedInUserAccount.setHasLoan(false);
                offerLoan(loggedInUserAccount);
            }
        } else {
            offerLoan(loggedInUserAccount);
            loggedInUserAccount.addTransaction("Loan Requested: +" + 150_000_000 + " Toman loan");
        }
    }

    //اگر کاربر وام گرفته باشد این تابع فراخوانی میشود و باید قسط پرداخت شود.
    private void payLoanInstallment(BankAccount loggedInUserAccount) {
        long monthlyPayment = 7_000_000;
        if (loggedInUserAccount.getBalance() < monthlyPayment) {
            System.out.println("\033[0;31m" + "Insufficient balance to pay the loan installment.");
            return;
        }
        if (loggedInUserAccount.getRemainingInstallments() == 0) {
            System.out.println("\033[0;35m" + "All loan installments have been paid off.");
            return;
        }

        loggedInUserAccount.withdraw(monthlyPayment);
        loggedInUserAccount.setRemainingInstallments(loggedInUserAccount.getRemainingInstallments() - 1);
        long remainingAmount = loggedInUserAccount.getRemainingLoanAmount() - monthlyPayment;
        loggedInUserAccount.setRemainingLoanAmount(remainingAmount);

        loggedInUserAccount.addTransaction("Paid Loan Installment: -" + monthlyPayment + " Toman");

        System.out.println("\033[0;35m" + "Loan installment paid successfully.");
        System.out.println("\033[0;35m" + "Your new balance: Toman " + loggedInUserAccount.getBalance());
        System.out.println("\033[0;35m" + "Remaining installments: " + loggedInUserAccount.getRemainingInstallments());
        System.out.println("\033[0;35m" + "Remaining loan amount: Toman " + remainingAmount);


        saveUsers();
    }


    //اگر کاربر وام نگرفته باشد یا وام گرفته و تمام قسط هایش واریز شده باشد این تابع فراخوانی میشود.
    private void offerLoan(BankAccount loggedInUserAccount) {
        System.out.println("\033[0;37m" + "We offer a loan of 150 million Toman with\nan 18% interest rate, divided into 24 installments.\nAfter paying the installments, the total payment\nwith interest is 180 million Toman,\nwith monthly installments of 7 million Toman.");

        System.out.println("\033[0;37m" + "Do you want to proceed with the loan? (1.Yes, 2.No)");
        int loanChoice;
        loanChoiceLabel:
        while (true) {
            String loanChoiceStr = input.next();
            try {
                loanChoice = Integer.parseInt(loanChoiceStr);
                if (loanChoice == 1) {
                    long loanAmount = 150_000_000;
                    loggedInUserAccount.deposit(loanAmount);
                    loggedInUserAccount.setHasLoan(true);
                    loggedInUserAccount.setRemainingInstallments(24);
                    loggedInUserAccount.setRemainingLoanAmount(180_000_000);
                    saveUsers();

                    System.out.println("\033[0;35m" + "Loan amount of 150 million Toman credited to your account.");
                    System.out.println("\033[0;35m" + "Your new balance: Toman " + loggedInUserAccount.getBalance());
                    break;
                } else if (loanChoice == 2) {
                    System.out.println("You chose not to proceed with the loan.");
                    break;
                } else {
                    System.err.println("Invalid choice. Please enter 1 for Yes or 2 for No.");
                    while (!input.hasNextInt()) {
                        System.err.println("Invalid entry, Enter again.");
                        input.next();
                    }
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid entry, Enter again.");
                continue;
            }
        }
    }

    //این متد تمام عملیات های انجام شده از ابتدای ساخت اکانت را ذخیره و در اخر هر متد فراخوانی میکند.
    private void ReportAccount(BankAccount loggedInUserAccount) {
        System.out.println("\033[0;35m" + "Account information:");
        System.out.println("\033[0;35m" + "Username: " + loggedInUserAccount.getUsername());
        System.out.println("\033[0;35m" + "Account Number: " + loggedInUserAccount.getAccountnumber());
        System.out.println("\033[0;35m" + "Balance: Toman " + loggedInUserAccount.getBalance());
        System.out.println("\033[0;35m" + "Transaction History:");

        List<String> transactions = loggedInUserAccount.getTransactionHistory();
        for (String transaction : transactions) {
            System.out.println("\033[0;35m" + transaction);
        }
    }


    private void CreateAccount() {
        //گرفتن نام کاربر و بررسی درست بودن شکل نوشتن نام و نام خانوادگی.
        input.nextLine();
        System.out.println("\033[0;37m" + "Enter your full name (separated by space):");
        String username;
        usernameLabel:
        while (true) {
            username = input.nextLine();
            String[] names = username.split(" ");
            if (names.length != 2) {
                System.err.println("Invalid input, Please enter your first name and last name separated by space.");
                continue usernameLabel;
            }
            String firstname = names[0];
            String lastname = names[1];
            if (!username.matches("[a-zA-Z\\s]+")) {
                System.err.println("Invalid characters detected, please enter only letters and spaces for your name.");
                continue usernameLabel;
            }
            break;
        }
        System.out.println("\033[0;37m" + "Enter your Password (must contain both letters and numbers):");
        String password;
        passwordLabel:
        while (true) {
            password = input.next();
            if (!password.matches(".*[a-zA-Z].*") || !password.matches(".*\\d.*")) {
                System.err.println("Password must contain both letters and numbers, Enter again.");
                continue passwordLabel;
            }
            break;
        }
        int accountnumber;
        while (true) {
            accountnumber = generateUniqueAccountNumber();
            if (!isAccountNumberExists(accountnumber)) {
                break;
            }
        }

        Users.add(new BankAccount(username, password, accountnumber));
        saveUsers();

        System.out.println("\033[0;35m" + "Registration successful.");
        System.out.println("\033[0;35m" + "Full name:" + username);
        System.out.println("\033[0;35m" + "Account number:" + accountnumber);
        System.out.println("\033[0;37m" + "**********************");
        new Main();
    }

    //متد برای اینکه عدد رندوم 4 رقمی تکراری نشان داده نشود.
    private static int generateUniqueAccountNumber() {
        Random random = new Random();
        return random.nextInt(1000, 10000);
    }

    //متد برای بررسی اینکه شماره حساب وجود داشته باشد.
    private static boolean isAccountNumberExists(int accountNumber) {
        for (BankAccount user : Users) {
            if (user.getAccountnumber() == accountNumber) {
                return true;
            }
        }
        return false;
    }

    private void saveUsers() {
        try {
            File myFile = new File("Users.txt");
            Gson gson = new Gson();
            FileWriter myFileWriter = new FileWriter(myFile);
            if (myFile.exists()) {
                for (int i = 0; i < Users.size(); i++) {
                    myFileWriter.write(gson.toJson(Users.get(i)));
                    if (i != Users.size() - 1) {
                        myFileWriter.write("\n");
                    }
                }
                myFileWriter.close();
            } else {
                myFile.createNewFile();
                for (int i = 0; i < Users.size(); i++) {
                    myFileWriter.write(gson.toJson(Users.get(i)));
                    if (i != Users.size() - 1) {
                        myFileWriter.write("\n");
                    }
                }
                myFileWriter.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }

    private void loadUsers() {
        try {
            File myFile = new File("Users.txt");
            Gson gson = new Gson();
            if (myFile.exists()) {
                Scanner myFileReader = new Scanner(myFile);
                Users.clear();
                while (myFileReader.hasNextLine()) {
                    Users.add(gson.fromJson(myFileReader.nextLine(), BankAccount.class));
                }
                myFileReader.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("IOException, " + e.getMessage());
        }
    }
}