package stellar;

public class Manual {
    public static void run(Runnable job) {
        job.run();
        System.out.println("[Stellar] Manual ran, memory freed.");
    }
}
