package stellar;

public class Arena {
    public static void run(Runnable job) {
        try (java.lang.foreign.Arena arena = java.lang.foreign.Arena.ofConfined()) {
            java.lang.foreign.MemorySegment segment = arena.allocate(1024);
            segment.set(java.lang.foreign.ValueLayout.JAVA_INT, 0, 42);
            int value = segment.get(java.lang.foreign.ValueLayout.JAVA_INT, 0);
            System.out.println("[Stellar] Real Arena allocated 1024 bytes, stored: " + value);
            job.run();
        }
        System.out.println("[Stellar] Real Arena cleared.");
    }
}
