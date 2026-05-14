import dev.detekt.gradle.Detekt
import dev.detekt.gradle.DetektCreateBaselineTask
import dev.detekt.gradle.extensions.DetektExtension

subprojects {
  pluginManager.apply("dev.detekt")

  extensions.configure<DetektExtension> {
    buildUponDefaultConfig = true
    config.setFrom(rootProject.files("config/detekt/detekt.yml"))
    parallel = true
    basePath.set(rootDir)
  }

  tasks.withType<Detekt>().configureEach {
    jvmTarget.set("17")
    exclude("**/build/**")
  }

  tasks.withType<DetektCreateBaselineTask>().configureEach {
    jvmTarget.set("17")
    exclude("**/build/**")
  }
}
