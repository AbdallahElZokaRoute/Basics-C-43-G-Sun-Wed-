plugins {
    alias(libs.plugins.android.application)
} //   Project Compile

android {
    namespace = "com.route.basicsc43gsunwed"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.route.basicsc43gsunwed"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            //   Compress Code  Apk ()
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
}  // Android Configuration OF The project

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)  // Unit Testing
    androidTestImplementation(libs.ext.junit) // Integration Testing
    androidTestImplementation(libs.espresso.core)
} // Code that needs another code