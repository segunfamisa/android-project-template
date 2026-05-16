plugins { `kotlin-dsl` }

dependencies {
  implementation(libs.android.gradle.plugin)
  implementation(libs.detekt.gradle.plugin)
  implementation(libs.kotlin.compose.gradle.plugin)
  implementation(libs.metro.gradle.plugin)
  implementation(libs.spotless.gradle.plugin)
}
