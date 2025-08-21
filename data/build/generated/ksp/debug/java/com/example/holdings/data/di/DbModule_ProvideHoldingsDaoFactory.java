package com.example.holdings.data.di;

import com.example.holdings.data.local.AppDb;
import com.example.holdings.data.local.HoldingsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DbModule_ProvideHoldingsDaoFactory implements Factory<HoldingsDao> {
  private final Provider<AppDb> dbProvider;

  public DbModule_ProvideHoldingsDaoFactory(Provider<AppDb> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public HoldingsDao get() {
    return provideHoldingsDao(dbProvider.get());
  }

  public static DbModule_ProvideHoldingsDaoFactory create(Provider<AppDb> dbProvider) {
    return new DbModule_ProvideHoldingsDaoFactory(dbProvider);
  }

  public static HoldingsDao provideHoldingsDao(AppDb db) {
    return Preconditions.checkNotNullFromProvides(DbModule.INSTANCE.provideHoldingsDao(db));
  }
}
