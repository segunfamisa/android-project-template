import com.diffplug.gradle.spotless.SpotlessExtension

plugins { id("com.diffplug.spotless") }

extensions.configure<SpotlessExtension> {
  kotlin {
    target("src/*/kotlin/**/*.kt", "src/*/java/**/*.kt")
    targetExclude("**/build/**")
    ktfmt().googleStyle().configure { it.setRemoveUnusedImports(true) }
  }

  kotlinGradle {
    target("*.gradle.kts", "build-logic/**/*.gradle.kts")
    targetExclude("**/build/**")
    ktfmt().googleStyle().configure { it.setRemoveUnusedImports(true) }
  }
}
