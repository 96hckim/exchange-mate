plugins {
    alias(libs.plugins.exchangemate.jvm.library)
    alias(libs.plugins.exchangemate.hilt)
}

dependencies {
    implementation(projects.domain)
    implementation(projects.dataResource)
}
