package com.petrochain.presentation.wallet;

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
public final class WalletViewModel_Factory implements Factory<WalletViewModel> {
  @Override
  public WalletViewModel get() {
    return newInstance();
  }

  public static WalletViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WalletViewModel newInstance() {
    return new WalletViewModel();
  }

  private static final class InstanceHolder {
    private static final WalletViewModel_Factory INSTANCE = new WalletViewModel_Factory();
  }
}
