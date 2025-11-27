plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.projectfairapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.projectfairapp"
        minSdk = flutter.minSdkVersion        // просто жестко указываем минимальный SDK
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.1"
    }

    buildTypes {
        getByName("debug") {
            // debug подпись встроена, ничего не трогаем
        }
        getByName("release") {
            // Используем debug подпись для установки на телефон
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

flutter {
    source = "../.."
}
