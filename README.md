# How to use?

JOML 2 is currently published to Sonatype's snapshots repository `https://central.sonatype.com/repository/maven-snapshots` as the Maven artifact `org.joml:joml2-<variant>:1.0.0-SNAPSHOT` and as assets [in the 1.0.0-SNAPSHOT GitHub release](https://github.com/JOML-CI/JOML2/releases/tag/1.0.0-SNAPSHOT).
There are currently four main variants:
- **fields**: mutable objects backed by primitive fields (identical to JOML 1) - artifacts `org.joml:joml2-fields` or `org.joml:joml2-fields-jdk9`
- **records**: immutable records backed by primitive fields - `org.joml:joml2-records` or `org.joml:joml2-records-jdk17`
- **simd**: mutable objects backed by Java primitive arrays and using the Java Vector API for arithmetic - `org.joml:joml2-simd`
- **value**: immutable JEP 401 value records - `org.joml:joml2-value`

## Maven Example

The following is a Maven pom.xml snippet for integrating JOML 2 with the records variant:

```xml
<repositories>
  <repository>
    <id>central-snapshots</id>
    <url>https://central.sonatype.com/repository/maven-snapshots</url>
    <releases><enabled>false</enabled></releases>
    <snapshots><enabled>true</enabled></snapshots>
  </repository>
</repositories>
...
<dependencies>
  <dependency>
    <groupId>org.joml</groupId>
    <artifactId>joml2-records</artifactId>
    <version>1.0.0-SNAPSHOT</version>
  </dependency>
</dependencies>
```

## Gradle Example

```Kotlin
repositories {
  mavenCentral()
  maven("https://central.sonatype.com/repository/maven-snapshots/") {
    mavenContent { snapshotsOnly() }
    content { includeGroup("org.joml") }
  }
}
...
dependencies {
  implementation("org.joml:joml2-records:1.0.0-SNAPSHOT")
}
```

# Bring Your Own Storage

Additionally, there are "Bring Your Own Storage" (BYOS) artifacts for all of these. Traditionally, with JOML 1, users had to instantiate JOML objects in order to do any arithmetic on matrices, quaternions and vectors.
With BYOS, there are now static methods that directly operate on a user-provided Java primitive array, NIO Buffer, MemorySegment or unsafe long address, avoiding having to allocate JOML 2 objects altogether.
If available, Java Vector API will also be used automatically for optimal performance here.

# Kotlin Support

The records and value variants also have Kotlin support classes provided by the `org.joml:joml2-records-kotlin` and `org.joml:joml2-value-kotlin` artifacts.
