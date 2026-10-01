// The scalar storage methods use core enums in public signatures, so callers need
// transitive access to org.joml2. Only this module can access the core Unsafe helpers.
module org.joml2.byos {
    exports org.joml2.ops;

    requires transitive org.joml2;
    requires static org.jspecify;
}
