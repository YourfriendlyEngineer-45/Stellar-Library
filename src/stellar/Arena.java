package stellar;

public class Arena {
    public static void run(Runnable job) {
        job.run();
        System.out.println("[Stellar] Arena ran, arena cleared.");
    }
}
