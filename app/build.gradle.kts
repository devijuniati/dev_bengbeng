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
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // MPAndroidChart untuk Grafik Panen
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}

// Mencegah duplikasi class experimental R
configurations.all {
    exclude(group = "androidx.annotation", module = "annotation-experimental")
}