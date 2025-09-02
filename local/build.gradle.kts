plugins {
    alias(libs.plugins.exchangemate.android.library)
    alias(libs.plugins.exchangemate.android.room)
    alias(libs.plugins.exchangemate.hilt)
}

android {
    namespace = "com.hckim.exchangemate.local"
}

dependencies {
    implementation(projects.data)
}