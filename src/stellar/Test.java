package stellar;

public class Test {
    public static void main(String[] args) {
        Manual.run(() -> System.out.println("Hello from Manual"));
        Arena.run(() -> System.out.println("Hello from Arena"));
        GC.run(() -> System.out.println("Hello from GC"));
        Native.run();
    }
}
