plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.pfn.automedia"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.pfn.automedia"
        minSdk = 28
        targetSdk = 35
        versionCode = 6
        versionName = "0.0.6"
    }
    flavorDimensions += "capability"
    productFlavors {
        create("standard") {
            dimension = "capability"
        }
        create("diagnostics") {
            dimension = "capability"
            applicationIdSuffix = ".diagnostics"
            versionNameSuffix = "-diagnostics"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.car.app:app:1.7.0")
    add("diagnosticsImplementation", "dev.rikka.shizuku:api:13.1.5")
    add("diagnosticsImplementation", "dev.rikka.shizuku:provider:13.1.5")
    testImplementation("junit:junit:4.13.2")
}
