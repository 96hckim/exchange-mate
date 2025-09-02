import java.util.Properties

plugins {
    alias(libs.plugins.exchangemate.android.library)
    alias(libs.plugins.exchangemate.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.hckim.exchangemate.remote"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        buildConfigField("String", "API_KEY", getApiKey())
    }
}

fun getApiKey(): String {
    val properties = Properties().apply {
        load(File(rootProject.rootDir, "local.properties").inputStream())
    }
    return properties.getProperty("api_key", "\"\"")
}

dependencies {
    implementation(projects.data)

    implementation(libs.kotlinx.serialization.json)
    implementation(libs.okhttp.logging)
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.kotlin.serialization)
}