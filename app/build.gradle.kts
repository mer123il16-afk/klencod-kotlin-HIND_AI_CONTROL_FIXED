plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.hind.aicontrol"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.hind.aicontrol"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "1.0.0"
    }
}
