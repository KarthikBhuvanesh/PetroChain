package com.petrochain.presentation.logistics;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class LogisticsViewModel_Factory implements Factory<LogisticsViewModel> {
  @Override
  public LogisticsViewModel get() {
    return newInstance();
  }

  public static LogisticsViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static LogisticsViewModel newInstance() {
    return new LogisticsViewModel();
  }

  private static final class InstanceHolder {
    private static final LogisticsViewModel_Factory INSTANCE = new LogisticsViewModel_Factory();
  }
}
