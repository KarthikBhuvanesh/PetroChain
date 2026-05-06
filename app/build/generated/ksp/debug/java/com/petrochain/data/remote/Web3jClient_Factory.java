package com.petrochain.data.remote;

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
public final class Web3jClient_Factory implements Factory<Web3jClient> {
  @Override
  public Web3jClient get() {
    return newInstance();
  }

  public static Web3jClient_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static Web3jClient newInstance() {
    return new Web3jClient();
  }

  private static final class InstanceHolder {
    private static final Web3jClient_Factory INSTANCE = new Web3jClient_Factory();
  }
}
