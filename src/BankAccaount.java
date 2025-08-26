public class BankAccaount {
    private int balance;
    public synchronized void withdraw(int amount) {
        if(balance >= amount) {
            balance -= amount;
            System.out.println("you withdraw-"+amount+"your balance-"+balance+" "+Thread.currentThread().getName());
        }else {
            System.out.println("you do not have enough money");
        }
    }
    public BankAccaount(int balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccaount accaount = new BankAccaount(200);
        Thread t1=new Thread(()->accaount.withdraw(100),Thread.currentThread().getName());
        Thread t2=new Thread(()->accaount.withdraw(50),Thread.currentThread().getName());
        Thread t3=new Thread(()->accaount.withdraw(50),Thread.currentThread().getName());
        t1.start();
        t2.start();
        t3.start();
    }
}
