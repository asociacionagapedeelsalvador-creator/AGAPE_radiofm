import java.util.Properties
import java.io.FileInputStream
import java.io.File

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}

android {
    namespace = "com.agape.agaperadiofm"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.agape.agaperadiofm"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            keyAlias = keystoreProperties["keyAlias"] as String?
            keyPassword = keystoreProperties["keyPassword"] as String?
            storeFile = keystoreProperties["storeFile"]?.let { rootProject.file(it as String) }
            storePassword = keystoreProperties["storePassword"] as String?
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            signingConfig = signingConfigs.getByName("release")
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
    buildFeatures {
        compose = true
    }
}

tasks.register<Exec>("createKeystore") {
    val storePassword = "Ag@pe1978GI"
    val keyPassword = "Ag@pe1978GI"
    val keyAlias = "agape_key"
    val keystoreFile = rootProject.file("agape-production.jks")

    onlyIf {
        if (keystoreFile.exists()) {
            logger.lifecycle("Keystore already exists at ${keystoreFile.absolutePath}, skipping creation.")
            false
        } else {
            true
        }
    }

    val executableName = if (System.getProperty("os.name").lowercase().contains("windows")) "keytool.exe" else "keytool"
    var keytoolExecutable = File(System.getProperty("java.home"), "bin/$executableName")
    
    if (!keytoolExecutable.exists()) {
        // Fallback for some JDK installations where java.home points to jre subfolder
        keytoolExecutable = File(System.getProperty("java.home"), "../bin/$executableName")
    }

    if (keytoolExecutable.exists()) {
        executable(keytoolExecutable.absolutePath)
    } else {
        executable("keytool") // Fallback to PATH
    }

    args(
        "-genkeypair", "-v",
        "-keystore", keystoreFile.absolutePath,
        "-alias", keyAlias,
        "-keyalg", "RSA",
        "-keysize", "2048",
        "-validity", "10000",
        "-storepass", storePassword,
        "-keypass", keyPassword,
        "-dname", "CN=Agape, OU=Radio, O=Agape, L=San Salvador, S=SS, C=SV",
        "-storetype", "PKCS12"
    )
    
    doFirst {
        logger.lifecycle("Running keytool from: ${executable}")
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}