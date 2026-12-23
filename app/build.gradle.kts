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
        versionCode = 5
        versionName = "0.0.5"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.car.app:app:1.7.0")
    testImplementation("junit:junit:4.13.2")
}
