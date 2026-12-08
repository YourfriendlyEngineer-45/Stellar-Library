package stellar;

public class Manual {
    public static void run(Runnable job) {
        java.lang.foreign.Arena arena = java.lang.foreign.Arena.ofConfined();
        java.lang.foreign.MemorySegment segment = arena.allocate(1024);
        segment.set(java.lang.foreign.ValueLayout.JAVA_INT, 0, 99);
        int value = segment.get(java.lang.foreign.ValueLayout.JAVA_INT, 0);
        System.out.println("[Stellar] Real Manual allocated 1024 bytes, stored: " + value);
        job.run();
        arena.close();
        System.out.println("[Stellar] Real Manual freed manually.");
    }
}
