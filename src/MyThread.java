public class MyThread extends  Thread{
    @Override
    public void run() {
        System.out.println("my thread run"+Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        new MyThread().start();
    }
}
