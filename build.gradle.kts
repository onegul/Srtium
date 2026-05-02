plugins {
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.multiplatform.library) apply false
    alias(libs.plugins.atomicfu) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.binary.compatibility.validator) apply false
    alias(libs.plugins.dokka) apply false
}

allprojects {
    group = "io.srtium"
    version = "0.1.0-SNAPSHOT"
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}