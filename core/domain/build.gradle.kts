plugins {
    kotlin("jvm")
}
kotlin { jvmToolchain(17) }

dependencies {
    implementation(project(":core:util"))
    api(libs.coroutines.core)
    implementation(libs.javax.inject)

    testImplementation(libs.junit)
    testImplementation(libs.truth)
    testImplementation(libs.coroutines.test)
    testImplementation(project(":core:testing"))
    testImplementation(libs.mockk)
}
