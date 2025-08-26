public class SingleThreadSafe {
    private static volatile SingleThreadSafe instance;
    public static synchronized SingleThreadSafe getInstance() {
        if (instance == null) {
            instance = new SingleThreadSafe();
        }
        return instance;
    }
}
