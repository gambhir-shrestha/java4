public class Bank {

    public static class bankAccount {
        private String accNumber;
        private double balance;

        public bankAccount(String accNumber, double balance) {
            this.accNumber = accNumber;
            this.balance = balance;
        }
        
        public String getAccNumber() {
            return accNumber;
        }
        
        public double getBalance() {
            return balance;
        }
        
        public void setaccNumber(String accNumber) {
            this.accNumber = accNumber;
        }
        
        public void setBalance(double balance) {
            this.balance = balance;
        }
        
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            } else {
                System.out.println("Invalid deposit amount");
            }
        }
        
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                this.balance -= amount;
            } else {
                System.out.println("Insufficient balance or invalid amount");
            }
        }
    }
    public static class saveingAccount extends bankAccount {
        private double interestRate;
        
        public saveingAccount(String accNumber, double balance, double interestRate) {
            super(accNumber, balance);
            this.interestRate = interestRate;
        }
        
        public double getInterestRate() {
            return interestRate;
        }
        
        public void setInterestRate(double interestRate) {
            this.interestRate = interestRate;
        }
        
        @Override
        public void withdraw(double amount) {

            if (getBalance() - amount >= 1000) {
                super.withdraw(amount);
                System.out.println("Withdrawn:" + amount + ". New Balance:" + getBalance() + ".");
            } else {
                System.out.println("Cannot Withdraw. insufficient Balance.");
            }
        }
        
        public void addInterest() {
            double interestAmount = getBalance() * (interestRate / 100.0);
            super.deposit(interestAmount);
            System.out.println("Interest Added: " + interestAmount + ".New Balance:" + getBalance() + ".");
        }
    }
    public static void main(String[] args) {
        saveingAccount saccount = new saveingAccount("acn123", 5000, 5.0);
        System.out.println("Account Created. The Balance is:" + saccount.getBalance());
        saccount.deposit(50000);
        System.out.println("After Deposit of 1000 the Balance becomes:" + saccount.getBalance());
        saccount.withdraw(25000);
        saccount.withdraw(8400);   
        saccount.addInterest();
        System.out.println("After Adding Interest the Balance becomes:" + saccount.getBalance());
    }
}