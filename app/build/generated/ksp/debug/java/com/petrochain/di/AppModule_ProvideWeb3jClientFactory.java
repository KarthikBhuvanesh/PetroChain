package com.petrochain.di;

import com.petrochain.data.remote.Web3jClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideWeb3jClientFactory implements Factory<Web3jClient> {
  @Override
  public Web3jClient get() {
    return provideWeb3jClient();
  }

  public static AppModule_ProvideWeb3jClientFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static Web3jClient provideWeb3jClient() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWeb3jClient());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideWeb3jClientFactory INSTANCE = new AppModule_ProvideWeb3jClientFactory();
  }
}
