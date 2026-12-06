pluginManagement {
    repositories {
        // ✅ Priority 1: Official sources (most reliable)
        gradlePluginPortal()
        google()
        mavenCentral()

        // ✅ Priority 2: Reliable Chinese mirrors (Huawei Cloud - stable)
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }

        // ❌ REMOVED: Aliyun mirrors (returning 502 Bad Gateway)
        // maven { url = uri("https://maven.aliyun.com/repository/google") }
        // maven { url = uri("https://maven.aliyun.com/repository/central") }
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "com.google.devtools.ksp") {
                useModule("com.google.devtools.ksp:com.google.devtools.ksp.gradle.plugin:1.9.25-1.0.14")
            }
        }
    }
    }

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // ✅ Priority 1: Official sources
        google()
        mavenCentral()

        // ✅ Priority 2: Reliable mirrors
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }

        // ✅ Priority 3: Additional fallbacks
        maven { url = uri("https://repo1.maven.org/maven2/") }
    }
    versionCatalogs {
        create("libs") {
            library("androidx-core-ktx", "androidx.core:core-ktx:1.15.0")
            library("androidx-lifecycle-runtime-ktx", "androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
            library("androidx-activity-compose", "androidx.activity:activity-compose:1.9.3")
            library("androidx-compose-bom", "androidx.compose:compose-bom:2024.06.00")
            library("androidx-compose-ui", "androidx.compose.ui:ui:2024.10.00")
            library("androidx-compose-ui-graphics", "androidx.compose.ui:ui-graphics:2024.10.00")
            library("androidx-compose-ui-tooling", "androidx.compose.ui:ui-tooling:2024.10.00")
            library("androidx-compose-ui-tooling-preview", "androidx.compose.ui:ui-tooling-preview:2024.10.00")
            library("androidx-compose-material3", "androidx.compose.material3:material3:2024.10.00")
            library("androidx-compose-material3-adaptive", "androidx.compose.material3:material3-adaptive:2024.10.00")
            library("androidx-compose-material-icons-extended", "androidx.compose.material:material-icons-extended:2024.10.00")
            library("androidx-compose-runtime", "androidx.compose.runtime:runtime:2024.10.00")
            library("androidx-compose-foundation", "androidx.compose.foundation:foundation:2024.10.00")
            library("androidx-constraintlayout-compose", "androidx.constraintlayout:constraintlayout-compose:1.1.0")
            library("androidx-navigation-compose", "androidx.navigation:navigation-compose:2.8.5")
            library("androidx-room-runtime", "androidx.room:room-runtime:2.6.1")
            library("androidx-room-ktx", "androidx.room:room-ktx:2.6.1")
            library("androidx-room-compiler", "androidx.room:room-compiler:2.6.1")
            library("androidx-datastore-preferences", "androidx.datastore:datastore-preferences:1.1.1")
            library("androidx-biometric", "androidx.biometric:biometric-ktx:1.2.0-alpha03")
            library("androidx-security-crypto", "androidx.security:security-crypto-ktx:1.1.0-alpha06")
            library("hilt-android", "com.google.dagger:hilt-android:2.51.1")
            library("hilt-compiler", "com.google.dagger:hilt-compiler:2.51.1")
            library("hilt-navigation-compose", "androidx.hilt:hilt-navigation-compose:1.2.0")
            library("kotlinx-coroutines-android", "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.1")
            library("kotlinx-serialization-json", "org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.1")
            library("coil-compose", "io.coil-kt:coil-compose:2.7.0")
            library("accompanist-permissions", "com.google.accompanist:accompanist-permissions:0.32.0")
            library("mochi-compose", "io.github.feice11:mochi-compose:0.3.0")
            library("junit", "junit:junit:4.13.2")
            library("androidx-junit", "androidx.test.ext:junit:1.2.1")
            library("androidx-espresso", "androidx.test.espresso:espresso-core:3.6.1")
            library("androidx-compose-test", "androidx.compose.ui:ui-test-junit4:2024.10.00")
            library("androidx-compose-test-manifest", "androidx.compose.ui:ui-test-manifest:2024.10.00")
            library("turbine", "app.cash.turbine:turbine:1.0.1")
            library("kotlinx-datetime", "org.jetbrains.kotlinx:kotlinx-datetime:0.6.0")
        }
    }
}

rootProject.name = "8"
include(":app")