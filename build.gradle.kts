plugins {
    java
    alias(libs.plugins.quarkus)
}

group = "io.fouad"
version = "1.0.0"

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    implementation(platform(libs.quarkus.bom))
    implementation(libs.quarkus.picocli)
}

quarkus {
    set("package.jar.enabled", "false")
    set("native.enabled", "true")
}