plugins {
    alias(hqlibs.plugins.androidApplication)
    alias(hqlibs.plugins.kotlinAndroid)
    alias(hqlibs.plugins.kotlinSerialization)
    alias(hqlibs.plugins.kapt)
    alias(hqlibs.plugins.hilt)
    alias(hqlibs.plugins.kotlinCompose)
}

android {
    namespace = "com.example.wellnesshq"
    compileSdk = 35
    defaultConfig { applicationId = "com.example.wellnesshq"; minSdk = 24; targetSdk = 35 }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }

    buildToolsVersion = "35.0.0"
    buildTypes {
        getByName("release") {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
configurations.all {
    exclude(group = "com.google.guava", module = "listenablefuture")
}
dependencies {
    implementation(hqlibs.androidx.core.splashscreen)

    // Compose BOM
    implementation(platform(hqlibs.compose.bom))
    implementation(hqlibs.compose.ui)
    implementation(hqlibs.compose.ui.graphics)
    implementation(hqlibs.compose.ui.tooling.preview)
    implementation(hqlibs.compose.material3)
    implementation(hqlibs.activity.compose)
    implementation(hqlibs.compose.navigation)

    // AndroidX core/runtime
    implementation(hqlibs.core.ktx)
    implementation(hqlibs.lifecycle.runtime.ktx)

    // Room
    implementation(hqlibs.room.runtime)
    implementation(hqlibs.room.ktx)
    implementation(hqlibs.androidx.compiler)
    implementation(hqlibs.androidx.constraintlayout)
    kapt(hqlibs.room.compiler)

    // Hilt
    implementation(hqlibs.hilt.android)
    kapt(hqlibs.hilt.compiler)
    implementation(hqlibs.hilt.navigation.compose)

    // Networking & serialization
    implementation(hqlibs.retrofit)
    implementation(hqlibs.okhttp)
    implementation(hqlibs.okhttp.logging)
    implementation(hqlibs.kotlinx.serialization.json)
    implementation(hqlibs.retrofit.kotlinx.serialization.converter)

    // Play Services
    implementation(hqlibs.play.services.location)
    implementation(hqlibs.play.services.maps)
    implementation(hqlibs.maps.compose)
    implementation("com.google.android.gms:play-services-maps:19.2.0")

    // Test
    testImplementation(hqlibs.junit)
    androidTestImplementation(hqlibs.androidx.junit)
    androidTestImplementation(hqlibs.espresso.core)
    androidTestImplementation(platform(hqlibs.compose.bom))
    androidTestImplementation(hqlibs.compose.ui.test.junit4)
    debugImplementation(hqlibs.compose.ui.tooling)
    debugImplementation(hqlibs.compose.ui.test.manifest)

    implementation(hqlibs.material)
    implementation("androidx.core:core-splashscreen:1.0.1")
//    implementation(hqlibs.androidx.material.pull.refresh)
}
