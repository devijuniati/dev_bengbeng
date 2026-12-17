plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.dev_bengbeng"

    // Ubah ke 36 agar cocok dengan library activity-ktx & core-ktx
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.dev_bengbeng"
        minSdk = 27
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // Aktifkan ViewBinding untuk Pertemuan 14
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // MPAndroidChart untuk Grafik Panen
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // Retrofit & Gson untuk koneksi ke Supabase
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Coroutines & LifecycleScope
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // ZXing untuk Generate QR Code (Pertemuan 14)
    implementation("com.google.zxing:core:3.5.2")

    // CameraX & ML Kit untuk Scan QR Code (Pertemuan 14)
    implementation("androidx.camera:camera-camera2:1.3.3")
    implementation("androidx.camera:camera-lifecycle:1.3.3")
    implementation("androidx.camera:camera-view:1.3.3")
    implementation("com.google.mlkit:barcode-scanning:17.2.0")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}

// Mencegah duplikasi class experimental R
configurations.all {
    exclude(group = "androidx.annotation", module = "annotation-experimental")
}








