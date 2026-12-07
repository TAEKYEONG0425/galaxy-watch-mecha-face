plugins {
    id("com.android.application")
}

android {
    namespace = "com.taekyeong.watchface.mecha"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.taekyeong.watchface.mecha"
        minSdk = 33
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
