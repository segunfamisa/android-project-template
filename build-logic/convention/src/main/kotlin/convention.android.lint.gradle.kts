import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension

subprojects {
  pluginManager.withPlugin("com.android.application") {
    extensions.configure<ApplicationExtension> { configureAndroidLint() }
  }

  pluginManager.withPlugin("com.android.library") {
    extensions.configure<LibraryExtension> { configureAndroidLint() }
  }
}

private fun ApplicationExtension.configureAndroidLint() {
  lint {
    abortOnError = true
    checkDependencies = true
    disable += setOf("AndroidGradlePluginVersion", "GradleDependency", "NewerVersionAvailable")
    explainIssues = true
    htmlReport = true
    sarifReport = true
    textReport = false
    warningsAsErrors = true
    xmlReport = true
  }
}

private fun LibraryExtension.configureAndroidLint() {
  lint {
    abortOnError = true
    checkDependencies = true
    disable += setOf("AndroidGradlePluginVersion", "GradleDependency", "NewerVersionAvailable")
    explainIssues = true
    htmlReport = true
    sarifReport = true
    textReport = false
    warningsAsErrors = true
    xmlReport = true
  }
}
