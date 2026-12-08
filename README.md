# Stellar Library - v2.0.0

One library. JVM + LLVM. GC + Manual + Arena. Real, not just print.

```java
Manual.run(() -> System.out.println("Hello from Manual"));
Arena.run(() -> System.out.println("Hello from Arena"));
GC.run(() -> System.out.println("Hello from GC"));
Native.run();
Built by SLMs and DATs. For Java devs who want Rust power without learning Rust.

v1.0.0: JVM only, real.
v2.0.0: JVM + LLVM bridge, real.
