package stellar;

public class GC {
    public static void run(Runnable job) {
        job.run();
        System.out.println("[Stellar] GC ran, GC handled it.");
    }
}
