plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.ksp)
}

val sdkCompile = providers.gradleProperty("sdk.compile").get().toInt()
val sdkMin = providers.gradleProperty("sdk.min").get().toInt()
val jvmTarget = providers.gradleProperty("jvm.target").get()

android {
    compileSdk = sdkCompile
    namespace = "com.example.holdings"
    defaultConfig {
        minSdk = sdkMin
        applicationId = "com.example.holdings"
        versionCode = 1
        versionName = "1.0"
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(jvmTarget)
        targetCompatibility = JavaVersion.toVersion(jvmTarget)
    }
}
dependencies {
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":feature-holdings"))

    implementation(libs.bundles.androidx.ui)
    implementation(libs.bundles.coroutines)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    testImplementation(libs.junit)
}
