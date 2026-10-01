// The SIMD math types use the Vector API directly. Java resolves the module on the module
// path. Classpath users need --add-modules jdk.incubator.vector at runtime.
module org.joml2 {
    exports org.joml2;
    exports org.joml2.internal.unsafe to org.joml2.byos;
    exports org.joml2.internal.simd to org.joml2.byos;

    requires static org.jspecify;
    requires jdk.unsupported;
    requires jdk.incubator.vector;
}
