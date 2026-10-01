// Records and value types use scalar math. The Vector API is optional because only the
// BYOS kernels use it, and they have scalar fallbacks. The default Unsafe backend needs
// jdk.unsupported.
module org.joml2 {
    exports org.joml2;
    exports org.joml2.internal.unsafe to org.joml2.byos;
    exports org.joml2.internal.simd to org.joml2.byos;

    requires static org.jspecify;
    requires jdk.unsupported;
    requires static jdk.incubator.vector;
}
