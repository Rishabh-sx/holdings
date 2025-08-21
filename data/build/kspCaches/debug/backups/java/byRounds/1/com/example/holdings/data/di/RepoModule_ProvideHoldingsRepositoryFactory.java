package com.example.holdings.data.di;

import com.example.holdings.data.local.HoldingsDao;
import com.example.holdings.data.remote.HoldingsApi;
import com.example.holdings.domain.repo.HoldingsRepository;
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
public final class RepoModule_ProvideHoldingsRepositoryFactory implements Factory<HoldingsRepository> {
  private final Provider<HoldingsApi> apiProvider;

  private final Provider<HoldingsDao> daoProvider;

  public RepoModule_ProvideHoldingsRepositoryFactory(Provider<HoldingsApi> apiProvider,
      Provider<HoldingsDao> daoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
  }

  @Override
  public HoldingsRepository get() {
    return provideHoldingsRepository(apiProvider.get(), daoProvider.get());
  }

  public static RepoModule_ProvideHoldingsRepositoryFactory create(
      Provider<HoldingsApi> apiProvider, Provider<HoldingsDao> daoProvider) {
    return new RepoModule_ProvideHoldingsRepositoryFactory(apiProvider, daoProvider);
  }

  public static HoldingsRepository provideHoldingsRepository(HoldingsApi api, HoldingsDao dao) {
    return Preconditions.checkNotNullFromProvides(RepoModule.INSTANCE.provideHoldingsRepository(api, dao));
  }
}
