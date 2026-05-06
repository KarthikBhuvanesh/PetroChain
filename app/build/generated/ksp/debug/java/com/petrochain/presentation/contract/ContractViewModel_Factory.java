package com.petrochain.presentation.contract;

import com.petrochain.domain.repository.ShipmentRepository;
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
public final class ContractViewModel_Factory implements Factory<ContractViewModel> {
  private final Provider<ShipmentRepository> repositoryProvider;

  public ContractViewModel_Factory(Provider<ShipmentRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ContractViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ContractViewModel_Factory create(Provider<ShipmentRepository> repositoryProvider) {
    return new ContractViewModel_Factory(repositoryProvider);
  }

  public static ContractViewModel newInstance(ShipmentRepository repository) {
    return new ContractViewModel(repository);
  }
}
