plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
}

val sdkCompile = providers.gradleProperty("sdk.compile").get().toInt()
val sdkMin = providers.gradleProperty("sdk.min").get().toInt()
val jvmTarget = providers.gradleProperty("jvm.target").get()

android {
    compileSdk = sdkCompile
    namespace = "com.example.holdings.data"
    defaultConfig {
        minSdk = sdkMin
    }
    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(jvmTarget)
        targetCompatibility = JavaVersion.toVersion(jvmTarget)
    }
    kotlinOptions {
        jvmTarget = jvmTarget
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(libs.bundles.coroutines)
    implementation(libs.bundles.retrofitFull)
    implementation(libs.bundles.roomFull)
    implementation(libs.moshi)
    implementation(libs.moshi.kotlin)
    implementation(libs.hilt.android)
    ksp(libs.room.compiler)
    ksp(libs.hilt.compiler)
}
