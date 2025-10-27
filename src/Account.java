public class Account {
    private int id;
    private int balance;

    Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getBalance() {
        return balance;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }
    public void show() {
        System.out.println("The balance is" + balance);
    }

    public void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
        }
        else {
            System.out.println("Insufficient balance");
        }
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Balance deposited");
    }
    public static void main(String []args){
        Account obj = new Account(1,100);
        obj.deposit(10);
        obj.show();
        obj.withdraw(10);
        obj.show();
    }
}
