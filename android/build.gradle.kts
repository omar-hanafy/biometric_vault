group = "io.github.omarhanafy.biometric_vault"
version = "1.0-SNAPSHOT"

rootProject.allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// The host supplies Kotlin. Flutter 3.44 applies the Kotlin Gradle plugin
// for AGP 9. Flutter 3.47 and later also support AGP's built-in Kotlin.
// https://docs.flutter.dev/release/breaking-changes/migrate-to-built-in-kotlin/for-plugin-authors
plugins {
    id("com.android.library")
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

android {
    namespace = "io.github.omarhanafy.biometric_vault"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        consumerProguardFiles("proguard.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        disable += "InvalidPackage"
    }
}

dependencies {
    implementation("androidx.biometric:biometric:1.1.0")
    // core 1.19.x requires compileSdk 37; use the latest release compatible
    // with Flutter's supported compileSdk 36.
    implementation("androidx.core:core:1.18.0")
    implementation("androidx.fragment:fragment:1.9.1")
    testImplementation("junit:junit:4.13.2")
}
