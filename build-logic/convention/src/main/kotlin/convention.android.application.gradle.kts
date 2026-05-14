import com.android.build.api.dsl.ApplicationExtension

plugins {
  id("com.android.application")
  id("convention.android.compose")
}

extensions.configure<ApplicationExtension> {
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    minSdk = 26
    targetSdk = 36
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes { release { optimization { enable = false } } }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
}
