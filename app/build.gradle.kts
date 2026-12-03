
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.duenos.myapplication"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.duenos.myapplication"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)

    // Unit testing
    testImplementation(libs.junit)

    // Android instrumentation testing
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)

    // Espresso Intents - FIX for missing package error
    androidTestImplementation("androidx.test.espresso:espresso-intents:3.6.1")

    // Android testing support
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test:rules:1.6.1")
}
