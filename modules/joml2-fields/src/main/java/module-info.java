// Both fields variants need jdk.unsupported for the default Unsafe backend. A static
// dependency would omit it from modular applications and jlink images. Only the matching
// BYOS module can use the internal helpers.
module org.joml2 {
    exports org.joml2;
    exports org.joml2.internal.unsafe to org.joml2.byos;

    requires static org.jspecify;
    requires jdk.unsupported;
}
