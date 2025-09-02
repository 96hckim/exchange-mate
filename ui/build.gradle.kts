plugins {
    alias(libs.plugins.exchangemate.android.library)
    alias(libs.plugins.exchangemate.android.library.compose)
    alias(libs.plugins.exchangemate.hilt)
}

android {
    namespace = "com.hckim.exchangemate.ui"
}

dependencies {
    implementation(projects.presentation)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.coil)
    implementation(libs.coil.compose)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.androidx.lifecycle.viewModelCompose)
    implementation(libs.androidx.navigation.compose)

    androidTestImplementation(libs.bundles.androidx.compose.ui.test)
}