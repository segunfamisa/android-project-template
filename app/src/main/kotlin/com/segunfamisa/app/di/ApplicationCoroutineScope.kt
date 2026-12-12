package com.segunfamisa.app.di

import dev.zacsweers.metro.Qualifier

/**
 * Marks the app-lifetime scope for explicitly orchestrated infrastructure work.
 *
 * UI state holders should use lifecycle-bound scopes. Repositories, use cases, and data sources
 * should expose suspend functions instead of launching work in this scope.
 */
@Target(
  AnnotationTarget.CLASS,
  AnnotationTarget.FIELD,
  AnnotationTarget.FUNCTION,
  AnnotationTarget.PROPERTY,
  AnnotationTarget.PROPERTY_GETTER,
  AnnotationTarget.VALUE_PARAMETER,
  AnnotationTarget.TYPE,
)
@Qualifier
annotation class ApplicationCoroutineScope
