plugins {
    `kotlin-dsl`
}
gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "com.acme.android.application"
            implementationClass = "com.acme.convention.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "com.acme.android.library"
            implementationClass = "com.acme.convention.AndroidLibraryConventionPlugin"
        }
        register("jvmLibrary") {
            id = "com.acme.jvm.library"
            implementationClass = "com.acme.convention.JvmLibraryConventionPlugin"
        }
    }
}
repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}
dependencies {
    implementation("com.android.tools.build:gradle:8.4.2")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.24")
}
