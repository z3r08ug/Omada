plugins {
    kotlin("jvm")
    alias(libs.plugins.serialization) // for kotlinx-serialization
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":core:util"))

    // Retrofit + OkHttp + Kotlinx Serialization
    implementation(libs.retrofit)
    implementation(libs.okhttp.logging)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.serialization.json)

    // Coroutines (for suspend functions)
    implementation(libs.coroutines.core)

    // Tests
    testImplementation(libs.junit)
}
