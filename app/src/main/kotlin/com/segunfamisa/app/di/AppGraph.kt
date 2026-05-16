package com.segunfamisa.app.di

import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Scope

@Scope annotation class AppScope

@DependencyGraph(AppScope::class)
interface AppGraph {
  val appInfo: AppInfo
}

@Inject
class AppInfo {
  val displayName = "Android Template"
}
