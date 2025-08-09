plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.kotlinKapt)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.example.wellnesshq"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.wellnesshq"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.6"
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"
    }
}

configurations.all {
    resolutionStrategy.eachDependency {
        if (requested.group == "org.jetbrains.kotlin" && requested.name.startsWith("kotlin-stdlib")) {
            useVersion("1.9.21")
        }
    }
}
dependencies {
    // Core & Lifecycle
    implementation(libs.androidxCoreKtx)
    implementation(libs.androidxLifecycleRuntimeKtx)
    implementation(libs.androidxActivityCompose)

    // Compose UI
    implementation(platform(libs.androidxComposeBom))
    implementation(libs.androidxUi)
    implementation(libs.androidxUiGraphics)
    implementation(libs.androidxUiToolingPreview)
    implementation(libs.androidxMaterial3)

    // Navigation
    implementation(libs.androidxNavigationRuntimeKtx)
    implementation(libs.androidxNavigationCompose)

    // Room
    implementation(libs.androidxRoomRuntime)
    implementation(libs.androidxRoomKtx)
    kapt(libs.androidxRoomCompiler)

    // Hilt
    implementation("com.google.dagger:hilt-android:2.51")
    kapt("com.google.dagger:hilt-android-compiler:2.51")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // Networking & JSON
    implementation(libs.serializationJson)
    implementation(libs.retrofit2)
    implementation(libs.retrofit2.kotlinx.serialization.converter.v080)
    implementation(libs.okhttp3)
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.21")

    // Location
    implementation(libs.playServicesLocation)

    // Unit tests
    testImplementation(libs.junit)

    // Instrumented tests
    androidTestImplementation(libs.androidxJunit)
    androidTestImplementation(libs.androidx.espresso.core.v370)
    androidTestImplementation(platform(libs.androidxComposeBom))
    androidTestImplementation(libs.ui.test.junit4)

    // Debug-only
    debugImplementation(libs.ui.test.manifest)    
    constraints {
        implementation("com.squareup:javapoet:1.13.0")
    }

}
