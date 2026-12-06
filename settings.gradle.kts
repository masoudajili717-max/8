pluginManagement {
    repositories {
        // Gradle Plugin Portal - یارب KSP، Hilt، یاهن‌یگالپ و Gradle
        gradlePluginPortal()

        // Google Maven Mirrors (یارب AGP و Android Tools)
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/central") }

        // Maven Central Mirrors
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }
        maven { url = uri("https://repo1.maven.org/maven2/") }
        mavenCentral()

        // Official (fallback - رگا VPN دنکی‌م راک دیراد)
        google()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "com.google.devtools.ksp") {
                useModule("com.google.devtools.ksp:com.google.devtools.ksp.gradle.plugin:2.0.20-1.0.14")
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // Maven Central Mirrors
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }
        maven { url = uri("https://repo1.maven.org/maven2/") }
        mavenCentral()

        // Google Maven Mirrors (یارب androidx، room، compose، biometric، و... )
        maven { url = uri("https://mirrors.huaweicloud.com/repository/maven/") }
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/central") }

        // Official fallbacks
        google()
    }
    versionCatalogs {
        create("libs") {
            library("androidx-core-ktx", "androidx.core:core-ktx:1.15.0")
            library("androidx-lifecycle-runtime-ktx", "androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
            library("androidx-activity-compose", "androidx.activity:activity-compose:1.9.3")
            library("androidx-compose-bom", "androidx.compose:compose-bom:2024.10.00")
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