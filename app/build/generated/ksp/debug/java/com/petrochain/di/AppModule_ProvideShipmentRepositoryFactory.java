package com.petrochain.di;

import com.petrochain.data.local.AppDatabase;
import com.petrochain.data.remote.Web3jClient;
import com.petrochain.domain.repository.ShipmentRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AppModule_ProvideShipmentRepositoryFactory implements Factory<ShipmentRepository> {
  private final Provider<AppDatabase> dbProvider;

  private final Provider<Web3jClient> web3jClientProvider;

  public AppModule_ProvideShipmentRepositoryFactory(Provider<AppDatabase> dbProvider,
      Provider<Web3jClient> web3jClientProvider) {
    this.dbProvider = dbProvider;
    this.web3jClientProvider = web3jClientProvider;
  }

  @Override
  public ShipmentRepository get() {
    return provideShipmentRepository(dbProvider.get(), web3jClientProvider.get());
  }

  public static AppModule_ProvideShipmentRepositoryFactory create(Provider<AppDatabase> dbProvider,
      Provider<Web3jClient> web3jClientProvider) {
    return new AppModule_ProvideShipmentRepositoryFactory(dbProvider, web3jClientProvider);
  }

  public static ShipmentRepository provideShipmentRepository(AppDatabase db,
      Web3jClient web3jClient) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideShipmentRepository(db, web3jClient));
  }
}
