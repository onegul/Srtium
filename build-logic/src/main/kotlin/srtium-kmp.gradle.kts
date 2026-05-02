@file:Suppress("UnstableApiUsage")

import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    explicitApi()

    compilerOptions {
        allWarningsAsErrors = false // set true once stabilized
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    android {
        namespace = "io.srtium.${project.name.removePrefix("srtium-")}"
        compileSdk { version = release(36) }
        minSdk { version = release(23) }
        compilerOptions {
            jvmTarget = JvmTarget.JVM_21
        }
        optimization {
            consumerKeepRules.publish = true
            consumerKeepRules.files.add(file("consumer-rules.pro"))
        }
    }

    iosArm64()
    iosSimulatorArm64()
    iosX64()

    jvm()

    sourceSets {
        all {
            languageSettings.apply {
                progressiveMode = true
            }
        }
    }
}