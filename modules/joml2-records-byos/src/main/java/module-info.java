// Public signatures use core enums, so callers need transitive access to org.joml2.
// SimdSupport.VECTOR_API selects scalar kernels when the Vector API is unavailable.
module org.joml2.byos {
    exports org.joml2.ops;

    requires transitive org.joml2;
    requires static org.jspecify;
    requires static jdk.incubator.vector;
}
