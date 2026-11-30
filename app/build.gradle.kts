plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val run = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()

android {
    namespace = "app.spotlight.listen"
    compileSdk = 34

    defaultConfig {
        applicationId = "app.spotlight.listen"
        minSdk = 24
        targetSdk = 34
        versionCode = run
        versionName = "1.0.$run"
    }

    // 固定签名：以后每次更新都能直接覆盖安装，不用先卸载
    signingConfigs {
        create("release") {
            storeFile = file("release.jks")
            storePassword = "spotlight123"
            keyAlias = "spotlight"
            keyPassword = "spotlight123"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
