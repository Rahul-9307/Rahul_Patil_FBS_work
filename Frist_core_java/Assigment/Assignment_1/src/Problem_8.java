
class BankAccount {

    int accountNumber;
    String holderName;
    double currentBalance;
    double interestRate;

    BankAccount() {
        this.accountNumber = 0;
        this.holderName = "Nothing";
        this.currentBalance = 0.0;
        this.interestRate = 0.0;
    }

    BankAccount(int accountNumber, String holderName, double currentBalance, double interestRate) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.currentBalance = currentBalance;
        this.interestRate = interestRate;
    }

    void display() {
        System.out.println(this.accountNumber);
        System.out.println(this.holderName);
        System.out.println(this.currentBalance);
        System.out.println(this.interestRate);
    }

    void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    int getAccountNumber() {
        return accountNumber;
    }

    String getHolderName() {
        return holderName;
    }

    double getCurrentBalance() {
        return currentBalance;
    }

    double getInterestRate() {
        return interestRate;
    }

    public String toString() {
        return "Account Number: " + accountNumber +
               "\nHolder Name: " + holderName +
               "\nCurrent Balance: " + currentBalance +
               "\nInterest Rate: " + interestRate;
    }

}

class Problem_8 {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        b1.display();

        BankAccount b2 = new BankAccount(123456, "Rahul", 50000.0, 7.5);
        b2.display();

        b1.setAccountNumber(654321);
        b1.setHolderName("Amit");
        b1.setCurrentBalance(75000.0);
        b1.setInterestRate(8.5);

        b1.display();

        System.out.println("Using Getters:");

        System.out.println(b1.getAccountNumber());
        System.out.println(b1.getHolderName());
        System.out.println(b1.getCurrentBalance());
        System.out.println(b1.getInterestRate());

        System.out.println("Using toString:");
        System.out.println(b1.toString());

        System.out.println("Hashcode of b1: " + b1.hashCode());
        System.out.println("Hashcode of b2: " + b2.hashCode());

    }

}
