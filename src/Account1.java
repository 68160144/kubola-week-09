public class Account1 {
    int accId;
    double balance;

    public Account1(int accId, double balance) {
        this.accId = accId;
        this.balance = balance;
    }
    public Account1(int accId) {
        this.accId = accId;
        this.balance = 0.0;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public void deposit(double amount) {
        balance = balance + amount;
    }
    public void withdraw(double amount) {
        if (balance < amount) {
            System.out.println("Not enough money to withdraw!!");
        } else {
            balance = balance - amount;
        }
    }
    public void display() {
        System.out.println("A/C no: " + accId + " Balance = " + balance);
    }
}
class Test1 {
    public static void main(String[] args) {

        Account1 a1 = new Account1(123, 100);
        Account1 a2 = new Account1(888);

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a1.withdraw(200);

        a1.display();
        a2.display();

        a2.withdraw(3000);

        a1.display();
        a2.display();

    }
}
