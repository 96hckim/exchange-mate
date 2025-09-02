plugins {
    alias(libs.plugins.exchangemate.android.library)
    alias(libs.plugins.exchangemate.hilt)
}

android {
    namespace = "com.hckim.exchangemate.presentation"
}

dependencies {
    implementation(projects.domain)
    implementation(projects.dataResource)

    implementation(libs.androidx.lifecycle.viewmodel.ktx)
}