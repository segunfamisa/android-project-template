package com.segunfamisa.app.core.coroutines

import kotlinx.coroutines.CoroutineDispatcher

/** Provides the dispatchers used by application code and replaceable test adapters. */
interface DispatcherProvider {
  val main: CoroutineDispatcher
  val io: CoroutineDispatcher
  val default: CoroutineDispatcher
}
