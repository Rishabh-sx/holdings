package com.example.holdings.feature.holdings.mvi;

import com.example.holdings.domain.repo.HoldingsRepository;
import com.example.holdings.domain.usecase.ObservePortfolioUseCase;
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
public final class HoldingsViewModel_Factory implements Factory<HoldingsViewModel> {
  private final Provider<ObservePortfolioUseCase> observePortfolioProvider;

  private final Provider<HoldingsRepository> repoProvider;

  public HoldingsViewModel_Factory(Provider<ObservePortfolioUseCase> observePortfolioProvider,
      Provider<HoldingsRepository> repoProvider) {
    this.observePortfolioProvider = observePortfolioProvider;
    this.repoProvider = repoProvider;
  }

  @Override
  public HoldingsViewModel get() {
    return newInstance(observePortfolioProvider.get(), repoProvider.get());
  }

  public static HoldingsViewModel_Factory create(
      Provider<ObservePortfolioUseCase> observePortfolioProvider,
      Provider<HoldingsRepository> repoProvider) {
    return new HoldingsViewModel_Factory(observePortfolioProvider, repoProvider);
  }

  public static HoldingsViewModel newInstance(ObservePortfolioUseCase observePortfolio,
      HoldingsRepository repo) {
    return new HoldingsViewModel(observePortfolio, repo);
  }
}
