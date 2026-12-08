package stellar;

public class GC {
    public static void run(Runnable job) {
        byte[] data = new byte[1024];
        data[0] = 7;
        System.out.println("[Stellar] Real GC allocated 1024 bytes, first byte: " + data[0]);
        job.run();
        data = null;
        System.gc();
        System.out.println("[Stellar] Real GC freed, GC handled it.");
    }
}
