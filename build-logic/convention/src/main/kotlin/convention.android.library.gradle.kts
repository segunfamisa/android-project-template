import com.android.build.api.dsl.LibraryExtension

plugins {
  id("com.android.library")
  id("convention.android.compose")
}

extensions.configure<LibraryExtension> {
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    minSdk = 26
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
}
