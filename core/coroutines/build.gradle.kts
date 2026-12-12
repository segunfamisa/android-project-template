plugins { id("convention.android.library") }

android { namespace = "com.segunfamisa.app.core.coroutines" }

dependencies {
  implementation(libs.coroutines.android)
  implementation(libs.coroutines.core)
}
