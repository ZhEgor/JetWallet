import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val signingProps = Properties()
val singingPropertiesFile = rootProject.file("app/signing-configs.properties")

if (singingPropertiesFile.exists()) {
    signingProps.load(FileInputStream(singingPropertiesFile))
}

android {
    namespace = "com.zhiroke.jetwallet"
    compileSdk {
        version =
            release(libs.versions.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
            }
    }

    defaultConfig {
        applicationId = "com.zhiroke.jetwallet"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()

        versionCode = libs.versions.versionCode.get().toInt()
        versionName = libs.versions.versionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        getByName("release") {
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    signingConfigs {
        register("prod") {
            storeFile = signingProps["prodSigningFileName"]?.let(rootProject::file)
            storePassword = "${signingProps["prodKeystorePassword"]}"
            keyAlias = "${signingProps["prodAlias"]}"
            keyPassword = "${signingProps["prodAliasPassword"]}"
        }
        register("dev") {
            storeFile = signingProps["devSigningFileName"]?.let(rootProject::file)
            storePassword = "${signingProps["devKeystorePassword"]}"
            keyAlias = "${signingProps["devAlias"]}"
            keyPassword = "${signingProps["devAliasPassword"]}"
        }
    }
    flavorDimensions += listOf("default")

    productFlavors {
        register("prod") {
            dimension = "default"
            resValue("string", "app_name", "JetWallet")
            signingConfig = signingConfigs.getByName("prod")
        }
        register("dev") {
            dimension = "default"
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-dev"
            resValue("string", "app_name", "JetWallet Dev")
            signingConfig = signingConfigs.getByName("dev")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
        resValues = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(projects.core.navigation)
    implementation(projects.core.common)
    implementation(projects.core.theme)
    implementation(projects.data)
    implementation(projects.domain)
    implementation(projects.presentation.mywallet)
    implementation(projects.presentation.auth)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.bundles.koin.android)
}
