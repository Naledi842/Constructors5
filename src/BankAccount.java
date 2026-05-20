public class BankAccount {
    String ownerName;
    double balance;
    BankAccount(String ownerName, double balance){
        this.ownerName =ownerName;
        this.balance = balance;

    }
    void showBalance(){
        System.out.println(ownerName);
        System.out.println("Balance is R" + balance);
    }
    public static void main(String[] args){
        BankAccount account1 = new BankAccount("Naledi", 5000);
        account1.showBalance();
    }
}
