import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension

val isHomeModule = project.findProperty("isHomeModule")?.toString()?.toBoolean() ?: false

if (isHomeModule) {
    apply(plugin = "com.android.application")
} else {
    apply(plugin = "com.android.library")
}

if (isHomeModule) {
    configure<ApplicationExtension> {
        namespace = "com.example.home"
        compileSdk {
            version = release(36) {
                minorApiLevel = 1
            }
        }
        defaultConfig {
            // 如果是独立运行，必须加 applicationId
            applicationId = "com.example.home"
            minSdk = 24
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }
} else {
    configure<LibraryExtension> {
        namespace = "com.example.home"
        compileSdk {
            version = release(36) {
                minorApiLevel = 1
            }
        }
        defaultConfig {
            minSdk = 24
            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }
}

dependencies {
    add("implementation", libs.androidx.appcompat)
    add("implementation", libs.androidx.core.ktx)
    add("implementation", libs.material)
    add("testImplementation", libs.junit)
    add("androidTestImplementation", libs.androidx.espresso.core)
    add("androidTestImplementation", libs.androidx.junit)
}
