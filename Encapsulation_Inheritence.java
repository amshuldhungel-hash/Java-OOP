public class Encapsulation_Inheritence {
    public static void main(String[] args){
        // System.out.println("Hello world");
        Bank_Account account = new Bank_Account();
        System.out.println("Initial balance is: " + account.getBalance());
        account.deposit(5000);
        System.err.println("After deposit: "+ account.getBalance());
        account.withdraw(2000);
        System.out.println("After withdraw: "+ account.getBalance());

        
    }
}

class Bank_Account{
    private double balance = 10000;
    
    void deposit(double amount){
        this.balance += amount;
    }

    public double getBalance(){
        // System.out.print("Balance is: " + this.balance);
        return this.balance;
    }

    void withdraw(double amount){
        this.balance -= amount;
    }

}