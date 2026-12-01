plugins { id("com.android.application"); id("org.jetbrains.kotlin.android"); id("org.jetbrains.kotlin.plugin.compose") }
android {
    namespace = "com.kinetiq.player.fireos"
    compileSdk = 36
    buildFeatures { compose = true }
    defaultConfig {
        applicationId = "com.kinetiq.player.fireos"
        minSdk = 28
        targetSdk = 35
        versionCode = (System.getenv("KINETIQ_BUILD_NUMBER") ?: "1").toInt()
        versionName = "1.2.0"
    }
    val keyFile = System.getenv("KINETIQ_KEYSTORE_PATH")
    if (!keyFile.isNullOrBlank()) {
        signingConfigs.create("aurora") {
            storeFile = file(keyFile)
            storePassword = System.getenv("KINETIQ_KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KINETIQ_KEY_ALIAS")
            keyPassword = System.getenv("KINETIQ_KEY_PASSWORD")
        }
        buildTypes.getByName("release").signingConfig = signingConfigs.getByName("aurora")
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
dependencies {
    val media = "1.5.1"
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.compose.foundation:foundation:1.9.1")
    implementation("androidx.compose.ui:ui:1.9.1")
    implementation("androidx.tv:tv-material:1.0.1")
    implementation("androidx.core:core:1.13.1")
    implementation("androidx.media3:media3-exoplayer:$media")
    implementation("androidx.media3:media3-exoplayer-hls:$media")
    implementation("androidx.media3:media3-exoplayer-dash:$media")
    implementation("androidx.media3:media3-ui:$media")
    implementation("androidx.media3:media3-datasource-okhttp:$media")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("io.github.dokar3:quickjs-kt:1.0.11")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20240303")
}

// JVM tests run against the desktop JNI library instead of Android JNI.
configurations.matching { it.name.endsWith("UnitTestRuntimeClasspath") }.configureEach {
    resolutionStrategy.dependencySubstitution {
        substitute(module("io.github.dokar3:quickjs-kt-android"))
            .using(module("io.github.dokar3:quickjs-kt-jvm:1.0.11"))
    }
}
