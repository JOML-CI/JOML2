import org.gradle.kotlin.dsl.support.serviceOf
import org.gradle.process.ExecOperations
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("org.jetbrains.kotlin.jvm") version "2.5.0" apply false
}

version = "1.0.0-SNAPSHOT"

// JEP 401 preview classes require the same JDK release for compilation and Javadoc.
val previewVersion = 28

class Variant(val storage: String, val java: Int, val description: String, val vectorApi: String)

val variants = mapOf(
    "joml2-fields"        to Variant("fields",  22, "scalar fields", "none"),
    "joml2-simd"         to Variant("simd",    22, "array-backed with Vector API SIMD", "required"),
    "joml2-fields-jdk9"   to Variant("fields",   9, "scalar fields, JDK 9+ baseline (no MemorySegment store/load)", "none"),
    "joml2-records"       to Variant("records", 22, "standalone immutable record types (JDK 22+)", "optional"),
    "joml2-records-jdk17" to Variant("records", 17, "standalone immutable record types, JDK 17 LTS baseline (no MemorySegment store/load)", "optional"),
    "joml2-value"         to Variant("value", previewVersion, "standalone value records (JEP 401 preview, JDK $previewVersion)", "optional"),
)

// OSGi wants a numeric micro and a dot before the qualifier: 1.0.0-SNAPSHOT -> 1.0.0.SNAPSHOT.
val osgiVersion = version.toString().replaceFirst('-', '.')

// OSGi headers of a binary jar.
fun Jar.bundle(name: String, description: String, symbolicName: String, exports: List<String>,
               imports: List<String>, javaVersion: Int, vararg extra: Pair<String, String>,
               requirements: List<String> = emptyList()) {
    manifest.attributes(linkedMapOf(
        "Bundle-ManifestVersion" to "2",
        "Bundle-Name" to name,
        "Bundle-Description" to description,
        "Bundle-SymbolicName" to symbolicName,
        "Bundle-Version" to osgiVersion,
        "Bundle-Vendor" to "JOML",
        "Bundle-DocURL" to "https://github.com/JOML-CI/JOML2",
        "Bundle-License" to "https://opensource.org/licenses/MIT",
        "Bundle-SCM" to "url=\"https://github.com/JOML-CI/JOML2\",connection=\"scm:git:https://github.com/JOML-CI/JOML2.git\"",
        "Bundle-Developers" to "httpdigest;name=\"Kai Burjack\";roles=\"architect,developer\"",
        "Export-Package" to exports.joinToString(",") { "$it;version=\"$osgiVersion\"" },
        "Import-Package" to imports.joinToString(","),
        // osgi.ee advertises every supported JavaSE level, so this reads "this one or newer".
        "Require-Capability" to (listOf("osgi.ee;filter:=\"(&(osgi.ee=JavaSE)(version=$javaVersion))\"") + requirements)
            .joinToString(","),
        *extra))
}

fun MavenPom.joml(pomName: String, pomDescription: String) {
    name = pomName
    description = pomDescription
    url = "https://github.com/JOML-CI/JOML2"
    inceptionYear = "2015"
    licenses { license { name = "MIT License"; url = "https://opensource.org/licenses/MIT" } }
    developers { developer { id = "httpdigest"; name = "Kai Burjack" } }
    scm {
        connection = "scm:git:https://github.com/JOML-CI/JOML2.git"
        developerConnection = "scm:git:ssh://github.com/JOML-CI/JOML2.git"
        url = "https://github.com/JOML-CI/JOML2"
    }
}

subprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "signing")
    group = "org.joml"
    version = rootProject.version

    configure<JavaPluginExtension> {
        withSourcesJar()
        withJavadocJar()
    }
    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.javaModuleVersion = version.toString()
    }
    tasks.withType<Jar>().configureEach {
        from(rootProject.file("LICENSE")) { into("META-INF") }
        manifest.attributes(linkedMapOf(
            // The JDK running the build, not the bytecode level.
            "Build-Jdk-Spec" to System.getProperty("java.specification.version"),
            "Implementation-Title" to project.name,
            "Implementation-Version" to version,
            "Implementation-Vendor" to "JOML",
            "Specification-Title" to "JOML 2",
            // The API line, not the patch level: 1.0.
            "Specification-Version" to version.toString().split('.').take(2).joinToString("."),
            "Specification-Vendor" to "JOML"))
    }
    // Each javadoc JVM would otherwise take a quarter of the machine's memory.
    tasks.withType<Javadoc>().configureEach { maxMemory = "1g" }
    // The native-image metadata belongs to the binary jar only.
    tasks.named<Jar>("sourcesJar") { exclude("META-INF/native-image/**") }
    configure<PublishingExtension> {
        publications.create<MavenPublication>("maven") { from(components["java"]) }
    }
    configure<SigningExtension> {
        sign(the<PublishingExtension>().publications)
        isRequired = !version.toString().endsWith("SNAPSHOT")
    }
}

// ─── The Java variants ───────────────────────────────────────────────────────
for ((artifactId, v) in variants) project(":$artifactId") {
    val preview = v.storage == "value"
    val javaVersion = v.java
    val toolchains = the<JavaToolchainService>()

    dependencies { "compileOnly"("org.jspecify:jspecify:1.0.1") }

    // --release cannot be combined with --add-exports, so pin source/target instead.
    configure<JavaPluginExtension> { sourceCompatibility = JavaVersion.toVersion(javaVersion) }
    tasks.named<JavaCompile>("compileJava") {
        if (javaVersion == 17 || preview) {
            javaCompiler.set(toolchains.compilerFor { languageVersion.set(JavaLanguageVersion.of(javaVersion)) })
        }
        // The Unsafe store/load backend reads jdk.internal.misc.
        options.compilerArgs.addAll(listOf("--add-exports", "java.base/jdk.internal.misc=org.joml2"))
        // Forked compilers have their own heap.
        options.forkOptions.memoryMaximumSize = "3g"
        if (preview) {
            // The value records carry @jdk.internal.vm.annotation.LooselyConsistentValue.
            options.compilerArgs.addAll(listOf("--enable-preview",
                "--add-exports", "java.base/jdk.internal.vm.annotation=org.joml2"))
            options.isFork = true
        }
        // JomlNest uses java.lang.classfile to replace record accessor calls with field reads.
        // The build JDK can read both records variants. Value records need the preview JDK.
        if (v.storage != "fields" && v.storage != "simd") {
            val tool = rootProject.file("modules/JomlNest.java")
            inputs.file(tool)
            val launcher = toolchains.launcherFor {
                languageVersion.set(JavaLanguageVersion.of(if (preview) javaVersion else Runtime.version().feature()))
            }
            val classes = destinationDirectory
            val exec = project.serviceOf<ExecOperations>()
            doLast("nest org.joml2") {
                exec.exec { commandLine(launcher.get().executablePath.asFile, tool, classes.get().asFile) }
            }
        }
    }
    // Documents the API only: javadoc runs on the classpath, without the module descriptor
    // and the internal packages, which resolve from the compiled classes instead.
    tasks.named<Javadoc>("javadoc") {
        modularity.inferModulePath = false
        exclude("module-info.java", "org/joml2/internal/**")
        if (preview) {
            javadocTool.set(toolchains.javadocToolFor { languageVersion.set(JavaLanguageVersion.of(javaVersion)) })
            val o = options as StandardJavadocDocletOptions
            o.addStringOption("source", "$javaVersion")
            o.addBooleanOption("-enable-preview", true)
            o.addStringOption("-add-exports", "java.base/jdk.internal.vm.annotation=ALL-UNNAMED")
        }
    }

    val displayName = "JOML 2 (${v.storage}, ${if (preview) "JEP 401 preview" else "JDK ${v.java}+"})"
    val description = "Java OpenGL Math Library: pre-built ${v.description} variant"
    tasks.named<Jar>("jar") {
        // Every variant has the same packages: sealing makes a second variant on the
        // classpath fail at class loading instead of silently mixing classes.
        manifest.attributes(mapOf("Sealed" to "true"))
        // All variants are bundle org.joml2, as they are module org.joml2: alternatives
        // a framework refuses to load side by side. The capability tells them apart. The
        // internal packages are the ones module-info exports to org.joml2.byos alone.
        bundle(displayName, description, "org.joml2",
            listOfNotNull("org.joml2", "org.joml2.internal.unsafe",
                if (v.vectorApi != "none") "org.joml2.internal.simd" else null),
            listOfNotNull("org.jspecify.annotations;resolution:=optional",
                "sun.misc;resolution:=optional", "jdk.internal.misc;resolution:=optional",
                if (preview) "jdk.internal.vm.annotation;resolution:=optional" else null,
                when (v.vectorApi) {
                    "required" -> "jdk.incubator.vector"
                    "optional" -> "jdk.incubator.vector;resolution:=optional"
                    else -> null
                }),
            javaVersion,
            "Provide-Capability" to "org.joml2.variant;storage=\"${v.storage}\";target:Long=$javaVersion" +
                ";javaTarget=\"$javaVersion${if (preview) "-preview" else ""}\";vectorApi=\"${v.vectorApi}\"")
    }

    configure<PublishingExtension> {
        publications.named<MavenPublication>("maven") { pom.joml(displayName, description) }
    }
}

// ─── The bring-your-own-storage *Ops of each variant ─────────────────────────
// modules/<artifactId>-byos: org.joml2.ops with its kernels and SIMD cells, module
// org.joml2.byos over the variant's module org.joml2, whose configuration, Math,
// enums and Unsafe access (exported to it alone) they run on.
for ((artifactId, v) in variants) project(":$artifactId-byos") {
    val preview = v.storage == "value"
    val javaVersion = v.java
    val toolchains = the<JavaToolchainService>()
    // The SIMD flavour of the *Ops is the one of the variants that use the Vector API.
    val simd = v.vectorApi != "none"

    dependencies {
        // The *Ops' signatures name the core's enums: an API dependency (compile scope).
        "api"(project(":$artifactId"))
        "compileOnly"("org.jspecify:jspecify:1.0.1")
    }
    configure<JavaPluginExtension> { sourceCompatibility = JavaVersion.toVersion(javaVersion) }
    tasks.named<JavaCompile>("compileJava") {
        if (javaVersion == 17 || preview) {
            javaCompiler.set(toolchains.compilerFor { languageVersion.set(JavaLanguageVersion.of(javaVersion)) })
        }
        options.forkOptions.memoryMaximumSize = "3g"
        if (preview) {
            // Reads the core's preview class files.
            options.compilerArgs.add("--enable-preview")
            options.isFork = true
        }
    }
    tasks.named<Javadoc>("javadoc") {
        modularity.inferModulePath = false
        exclude("module-info.java", "org/joml2/internal/**")
        if (preview) {
            javadocTool.set(toolchains.javadocToolFor { languageVersion.set(JavaLanguageVersion.of(javaVersion)) })
            val o = options as StandardJavadocDocletOptions
            o.addStringOption("source", "$javaVersion")
            o.addBooleanOption("-enable-preview", true)
            o.addStringOption("-add-exports", "java.base/jdk.internal.vm.annotation=ALL-UNNAMED")
        }
    }

    val core = "JOML 2 (${v.storage}, ${if (preview) "JEP 401 preview" else "JDK ${v.java}+"}"
    val displayName = "$core, bring-your-own-storage *Ops)"
    val description = "Java OpenGL Math Library: the allocation-free bring-your-own-storage *Ops (over " +
            "float[]/double[], NIO buffers, MemorySegment and native addresses) of the pre-built " +
            "${v.description} variant, $artifactId"
    tasks.named<Jar>("jar") {
        manifest.attributes(mapOf("Sealed" to "true"))
        val major = version.toString().substringBefore('.').toInt()
        val minor = version.toString().split('.')[1]
        val range = "version=\"[$major.$minor,${major + 1})\""
        bundle(displayName, description, "org.joml2.byos", listOf("org.joml2.ops"),
            listOfNotNull("org.joml2;$range", "org.joml2.internal.unsafe;$range",
                if (simd) "org.joml2.internal.simd;$range" else null,
                "org.jspecify.annotations;resolution:=optional",
                if (simd) "jdk.incubator.vector;resolution:=optional" else null),
            javaVersion,
            // Every variant's core is bundle org.joml2 with the same packages: this picks its own.
            requirements = listOf("org.joml2.variant;filter:=\"(&(storage=${v.storage})" +
                "(javaTarget=$javaVersion${if (preview) "-preview" else ""}))\""))
    }
    configure<PublishingExtension> {
        publications.named<MavenPublication>("maven") { pom.joml(displayName, description) }
    }
}

// ─── Kotlin extensions over the immutable types ──────────────────────────────
// Compiled against joml2-records, and published twice: as joml2-records-kotlin and,
// byte-identical, as joml2-value-kotlin (the value API is signature-identical, and
// kotlinc cannot read preview class files).
project(":joml2-records-kotlin") {
    apply(plugin = "org.jetbrains.kotlin.jvm")

    dependencies {
        "api"(project(":joml2-records"))
        // The stdlib of the add-on's API level, not of the compiler.
        "implementation"("org.jetbrains.kotlin:kotlin-stdlib:2.2.0")
    }
    // Usable from Kotlin 2.2 on, not only from the compiler's own version.
    configure<KotlinJvmProjectExtension> {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_22
            languageVersion = KotlinVersion.KOTLIN_2_2
            apiVersion = KotlinVersion.KOTLIN_2_2
        }
    }
    configure<JavaPluginExtension> { sourceCompatibility = JavaVersion.VERSION_22 }
    // module-info.java exports a package only the Kotlin compiler produces.
    tasks.named<JavaCompile>("compileJava") {
        val kotlinClasses = tasks.named<KotlinCompile>("compileKotlin").flatMap { it.destinationDirectory }
        options.compilerArgumentProviders.add(CommandLineArgumentProvider {
            listOf("--patch-module", "org.joml2.kotlin=${kotlinClasses.get().asFile}")
        })
    }
    // No Java API to document; Central accepts the empty javadoc jar.
    tasks.named("javadoc") { enabled = false }
    // Writes the same file as `sourcesJar`, whose content (Kotlin + module-info.java) is the published one.
    tasks.named("kotlinSourcesJar") { enabled = false }
    // Both publications ship the same jars, so both sign tasks write the same .asc files.
    tasks.withType<AbstractPublishToMaven>().configureEach { dependsOn(tasks.withType<Sign>()) }
    tasks.named<Jar>("jar") {
        // The same jar under two artifactIds: a build pulling both has org.joml2.kotlin twice.
        manifest.attributes(mapOf("Sealed" to "true"))
        val major = version.toString().substringBefore('.').toInt()
        val minor = version.toString().split('.')[1]
        bundle("JOML 2 (Kotlin extensions)",
            "Kotlin operator/infix/destructuring/indexing extensions over the immutable JOML 2 types",
            "org.joml2.kotlin", listOf("org.joml2.kotlin"),
            listOf("org.joml2;version=\"[$major.$minor,${major + 1})\"", "kotlin", "kotlin.jvm", "kotlin.jvm.internal"),
            22)
    }

    fun description(variant: String) = "Kotlin operator/infix/destructuring/indexing extensions over the " +
            "immutable $variant types (joml2-$variant). Java-only users need only joml2-$variant."
    configure<PublishingExtension> {
        publications.named<MavenPublication>("maven") {
            pom.joml("JOML 2 (records, Kotlin extensions)", description("records"))
        }
        publications.create<MavenPublication>("valueKotlin") {
            artifactId = "joml2-value-kotlin"
            artifact(tasks.named("jar"))
            artifact(tasks.named("sourcesJar"))
            artifact(tasks.named("javadocJar"))
            pom.joml("JOML 2 (value, Kotlin extensions)", description("value"))
            pom.withXml(valueKotlinDependencies(version.toString()))
        }
    }
}

// A top-level function, so the action captures only the version string - the
// configuration cache cannot serialize a reference to the build script.
fun valueKotlinDependencies(version: String) = Action<XmlProvider> {
    val deps = asNode().appendNode("dependencies")
    for ((artifact, scope) in listOf("org.joml:joml2-value:$version" to "compile",
                                     "org.jetbrains.kotlin:kotlin-stdlib:2.2.0" to "runtime")) {
        val (g, a, v) = artifact.split(':')
        deps.appendNode("dependency").apply {
            appendNode("groupId", g); appendNode("artifactId", a); appendNode("version", v); appendNode("scope", scope)
        }
    }
}
