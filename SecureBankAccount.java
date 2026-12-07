class BankAccount{
    private double balance;

    BankAccount(double balance){
        this.balance = balance;
    }

    public double deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid deposit amount. Deposit not made. Current balance: " + this.balance);
        }else{
            this.balance += amount;
            System.out.println("Deposited: " + amount);
            System.out.println("Deposit successful. New balance: " + this.balance);
        }
        return balance;
    }

    public double withdraw(double amount){
        if(amount < 0){
            System.out.println("Invalid withdraw amount. Withdraw not made. Current balance: " + this.balance);
        }else if(amount > balance){
            System.out.println("Insufficient funds. Withdrawal denied.");
        }else{
            this.balance -= amount;
            System.out.println("Withdrew: " + amount);
            System.out.println("Withdrawal successful. New balance: " + this.balance);
        }
        return balance;
    }

    public double getBalance(){
        return balance;
    }
}


public class SecureBankAccount {
    public static void main(String[] args){
        BankAccount acc = new BankAccount(100.0);
        // System.out.println("Current Balance: " + acc.getBalance());
        acc.deposit(50);
        acc.withdraw(200);
    }
}
