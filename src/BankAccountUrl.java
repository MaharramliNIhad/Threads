import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccountUrl {
    private int balance=100;
    private final Lock lock=new ReentrantLock();
    public void withdraw(int amount){
        lock.lock();
        if (balance >=amount){
            balance-=amount;
            System.out.println("you withdraw-"+amount+"your balance-"+balance+" "+Thread.currentThread().getName());
        }else {
            System.out.println("do not have enough money to withdraw");
        }
        lock.unlock();
    }
    public static void main(String[]args){
        BankAccountUrl bankAccountUrl=new BankAccountUrl();
        Thread t1=new Thread(()->bankAccountUrl.withdraw(100),Thread.currentThread().getName());
        Thread t2=new Thread(()->bankAccountUrl.withdraw(100),Thread.currentThread().getName());
        t1.start();
        t2.start();
    }
}
