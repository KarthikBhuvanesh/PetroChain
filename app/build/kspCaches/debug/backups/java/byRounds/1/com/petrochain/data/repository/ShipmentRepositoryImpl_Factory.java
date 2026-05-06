package com.petrochain.data.repository;

import com.petrochain.data.local.ShipmentDao;
import com.petrochain.data.remote.Web3jClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ShipmentRepositoryImpl_Factory implements Factory<ShipmentRepositoryImpl> {
  private final Provider<ShipmentDao> daoProvider;

  private final Provider<Web3jClient> web3jClientProvider;

  public ShipmentRepositoryImpl_Factory(Provider<ShipmentDao> daoProvider,
      Provider<Web3jClient> web3jClientProvider) {
    this.daoProvider = daoProvider;
    this.web3jClientProvider = web3jClientProvider;
  }

  @Override
  public ShipmentRepositoryImpl get() {
    return newInstance(daoProvider.get(), web3jClientProvider.get());
  }

  public static ShipmentRepositoryImpl_Factory create(Provider<ShipmentDao> daoProvider,
      Provider<Web3jClient> web3jClientProvider) {
    return new ShipmentRepositoryImpl_Factory(daoProvider, web3jClientProvider);
  }

  public static ShipmentRepositoryImpl newInstance(ShipmentDao dao, Web3jClient web3jClient) {
    return new ShipmentRepositoryImpl(dao, web3jClient);
  }
}
