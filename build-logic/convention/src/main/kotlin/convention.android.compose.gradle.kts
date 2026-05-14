import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

plugins { id("org.jetbrains.kotlin.plugin.compose") }

pluginManager.withPlugin("com.android.application") {
  extensions.configure<ApplicationExtension> { buildFeatures { compose = true } }
}

pluginManager.withPlugin("com.android.library") {
  extensions.configure<LibraryExtension> { buildFeatures { compose = true } }
}

extensions.configure<KotlinAndroidProjectExtension> {
  compilerOptions { jvmTarget.set(JvmTarget.JVM_17) }
}
