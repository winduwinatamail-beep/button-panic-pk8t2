plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val defaultAppUrl = "https://ais-pre-jxp5h2v6kfdekamx2r3gx5-1029013435247.asia-east1.run.app"
val safeHttpsUrlRegex = Regex("^https://[A-Za-z0-9._~:/?#\\[\\]@!$&'()*+,;=-]+$")
val configuredAppUrl = (project.findProperty("appUrl") as String?)
    ?.trim()
    ?.takeIf { safeHttpsUrlRegex.matches(it) }
    ?: defaultAppUrl

android {
    namespace = "id.pesonakahuripan8.buttonpanic"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.pesonakahuripan8.buttonpanic"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"

        buildConfigField("String", "APP_URL", "\"$configuredAppUrl\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isDebuggable = true
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")
}
