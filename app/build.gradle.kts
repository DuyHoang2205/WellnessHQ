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

    buildFeatures { compose = true }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.6" }

    // Export Room schemas to silence the warning and enable schema history
    sourceSets["androidTest"].assets.srcDir("$projectDir/schemas")
}

kapt {
    correctErrorTypes = true
    arguments {
        arg("room.schemaLocation", "$projectDir/schemas")
        arg("room.incremental", "true")
    }
}

dependencies {
    // Core & lifecycle
    implementation(libs.androidxCoreKtx)
    implementation(libs.androidxLifecycleRuntimeKtx)
    implementation(libs.androidxActivityCompose)

    // Compose (managed by BOM)
    implementation(platform(libs.androidxComposeBom))
    implementation(libs.androidxUi)
    implementation(libs.androidxUiGraphics)
    implementation(libs.androidxUiToolingPreview)
    implementation(libs.androidxMaterial3)
    // Icons (needed for ArrowBack etc.)
    implementation("androidx.compose.material:material-icons-extended")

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

    // Location
    implementation(libs.playServicesLocation)

    // Tests
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidxJunit)
    androidTestImplementation(libs.androidx.espresso.core.v370)
    androidTestImplementation(platform(libs.androidxComposeBom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.test.manifest)

    constraints {
        implementation("com.squareup:javapoet:1.13.0")
    }
}

configurations.all {
    resolutionStrategy.force("com.squareup:javapoet:1.13.0")
}
