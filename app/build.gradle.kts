
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.havendaxa_attendance"
    compileSdk = 35
//Haven123
    defaultConfig {
        applicationId = "com.example.havendaxa_attendance"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        dataBinding =true
        viewBinding= true
    }
}
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.espresso.core)
    implementation ("androidx.compose.material:material-icons-extended:1.7.8")
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("com.google.accompanist:accompanist-navigation-animation:0.34.0")
    implementation ("androidx.compose.material3:material3-window-size-class:1.1.2")
    implementation ("com.squareup.retrofit2:retrofit:2.9.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation ("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.1")
    implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
    implementation ("androidx.compose.runtime:runtime-livedata:1.5.0")
    implementation ("com.google.android.material:material:1.9.0")
    implementation ("com.airbnb.android:lottie:5.2.0")
    implementation("androidx.compose.material3:material3:1.2.1") // Or the latest stable version
    implementation ("androidx.compose.material:material:1.6.7") // Or your current compose version
    implementation ("androidx.compose.ui:ui-tooling-preview:1.6.7")
    implementation ("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.0")
    implementation(libs.firebase.dataconnect)
    implementation(libs.transport.runtime) // Or latest
    debugImplementation ("androidx.compose.ui:ui-tooling:1.6.7")
    implementation ("com.google.code.gson:gson:2.10.1") // Or the latest version
    implementation("io.coil-kt:coil-compose:2.4.0")
    implementation ("com.google.android.gms:play-services-location:21.0.1")


    implementation ("io.ktor:ktor-client-core:2.3.4")                // Core Ktor client
    implementation ("io.ktor:ktor-client-cio:2.3.4" )                 // CIO engine for Ktor client
    implementation ("io.ktor:ktor-client-json:2.3.4"  )               // JSON support
    implementation ("io.ktor:ktor-client-serialization:2.3.4" )       // Kotlinx Serialization support
    implementation ("io.ktor:ktor-client-content-negotiation:2.3.4" ) // Content negotiation (if needed)
    implementation ("org.jetbrains.kotlinx:kotlinx-serialization-json:1.5.1") // Kotlinx serialization JSON
    // Compose dependencies (add your usual compose ones here)
    implementation ("androidx.compose.ui:ui:1.4.3")
    implementation ("androidx.compose.material:material:1.4.3")
    implementation ("androidx.compose.ui:ui-tooling-preview:1.4.3")
    // etc...
    // Kotlin coroutines
    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    // Optional: for org.json if you want to parse JSON without kotlinx.serialization
    implementation ("org.json:json:20230227")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.1")
    // Retrofit for Networking
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    implementation ("com.squareup.retrofit2:converter-scalars:2.9.0")
    // Ktor Client Core
    implementation("io.ktor:ktor-client-core:2.3.11") // Or the latest stable version

    // Ktor Client CIO (or another engine like Android for Android-specific)
    implementation("io.ktor:ktor-client-cio:2.3.11") // Or the latest stable version

    // Ktor Client Content Negotiation
    implementation("io.ktor:ktor-client-content-negotiation:2.3.11") // Or the latest stable version

    // Ktor Serialization (for kotlinx.serialization integration)
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.11") // This provides the `json` function
    // Kotlinx Serialization runtime
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3") // Or the latest stable version
    implementation("com.airbnb.android:lottie-compose:6.1.0") // ✅ latest version as of 2025
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout) // Use the latest version
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation("androidx.media3:media3-exoplayer:1.1.0")
    implementation("org.jsoup:jsoup:1.16.1")

}