package com.segunfamisa.app.di

import com.segunfamisa.app.core.coroutines.AndroidDispatcherProvider
import com.segunfamisa.app.core.coroutines.DispatcherProvider
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.Scope
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

@Scope annotation class AppScope

@DependencyGraph(AppScope::class)
interface AppGraph {
  val appInfo: AppInfo

  @Provides fun provideDispatcherProvider(): DispatcherProvider = AndroidDispatcherProvider()

  @Provides
  @SingleIn(AppScope::class)
  @ApplicationCoroutineScope
  fun provideApplicationCoroutineScope(dispatchers: DispatcherProvider): CoroutineScope =
    CoroutineScope(SupervisorJob() + dispatchers.default)
}

@Inject
class AppInfo {
  val displayName = "Android Template"
}
