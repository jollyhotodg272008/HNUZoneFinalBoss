plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.googleAndroidLibrariesMapsplatformSecretsGradlePlugin)
    // If you are using data binding (more complex) for your binding classes:
    // id("kotlin-kapt") // Add this line if you intend to use Data Binding
}

android {
    namespace = "com.example.hnuzonefinalboss"
    compileSdk = 35 // Temporarily reverting to AGP 8.4.2's tested SDK for stability during troubleshooting
    // You can try 36 again later once core compilation issues are resolved.

    defaultConfig {
        applicationId = "com.example.hnuzonefinalboss"
        minSdk = 24 // Correct for Sceneform
        targetSdk = 35 // Aligning with compileSdk for now
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false // Changed from isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }

    // --- ADD THIS BLOCK ---
    buildFeatures {
        // Enable View Binding (generally preferred for simplicity if you don't need Data Binding's two-way binding etc.)
        viewBinding = true

        // OR, if you are intentionally using Data Binding:
        // dataBinding = true // If you use this, ensure the 'kotlin-kapt' plugin is active at the top
    }
    // --- END OF ADDED BLOCK ---
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.photoview) // Assuming this is for image viewing, unrelated to current errors
    implementation(libs.androidx.activity)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.2")
    implementation("androidx.fragment:fragment-ktx:1.8.0")
    implementation(libs.play.services.maps)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
