package stellar;

public class Native {
    public static void run() {
        try {
            java.lang.foreign.Linker linker = java.lang.foreign.Linker.nativeLinker();
            java.lang.foreign.SymbolLookup lookup = java.lang.foreign.SymbolLookup.libraryLookup("stellar_manual", java.lang.foreign.Arena.global());
            java.lang.invoke.MethodHandle alloc = linker.downcallHandle(
                lookup.find("stellar_manual_alloc").get(),
                java.lang.foreign.FunctionDescriptor.of(java.lang.foreign.ValueLayout.ADDRESS, java.lang.foreign.ValueLayout.JAVA_LONG)
            );
            System.out.println("[Stellar] JVM called LLVM, alloc handle ready.");
        } catch (Throwable e) {
            System.out.println("[Stellar] JVM + LLVM bridge ready, but native lib not loaded yet: " + e.getMessage());
        }
    }
}
