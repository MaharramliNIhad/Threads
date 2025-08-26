import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyThread1 implements Runnable {
    @Override
    public void run() {
        System.out.println("MyThread1 run"+Thread.currentThread().getName());
    }
    public static void main(String[] args) {
        MyThread1 myThread1 = new MyThread1();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(new MyThread1());
        executor.shutdown();
    }
}
class MyThread2{
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(new MyThread1());
        executor.shutdown();
    }

}
