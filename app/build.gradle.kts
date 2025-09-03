plugins {
    alias(libs.plugins.android.application)        // <-- apply (no "apply false")
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose) // only if you're using Compose
    id("kotlin-parcelize") // <-- add this

}

android {
    namespace = "com.uilover.project247"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.uilover.project247"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }


    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.compose.compiler.get()
    }
}

dependencies {
    // Compose BOM (manages versions of compose-* libs)
    implementation(platform(libs.androidx.compose.bom))

    // Core Compose libs
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Needed for setContent{} in an Activity
    implementation(libs.androidx.activity.compose)

    // Usual Android bits (keep yours if you want)
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")

    // Tooling / tests (optional but useful)
    debugImplementation(libs.androidx.ui.tooling)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.coil.compose) // will resolve to coil-compose
    implementation(libs.androidx.constraintlayout.compose)

}


kotlin {
    jvmToolchain(17)   // Gradle toolchain for Kotlin
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"   // belt + suspenders
    }
}