public class Monitor {
    private String name;
    public Monitor(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
class DeadLock {
    public static void main(String[] args) {
        Monitor m1 = new Monitor("DeadLock1");
        Monitor m2 = new Monitor("DeadLock2");
        Thread thread=new Thread(() ->{
            synchronized (m1) {
                System.out.println(Thread.currentThread().getName()+"thread1");

            try {
                Thread.sleep(1000);
            }catch (Exception ignored){

            }
            synchronized (m2) {
                System.out.println(Thread.currentThread().getName()+"thread2");
            }
        }});
        Thread thread1=new Thread(() ->{
            synchronized (m2) {
                System.out.println(Thread.currentThread().getName()+"thread2");

            try {
                Thread.sleep(1000);
            }catch (Exception ignored){

            }
            synchronized (m1) {
                System.out.println(Thread.currentThread().getName()+"thread1");
            }
        }});
        thread.start();
        thread1.start();
}}
