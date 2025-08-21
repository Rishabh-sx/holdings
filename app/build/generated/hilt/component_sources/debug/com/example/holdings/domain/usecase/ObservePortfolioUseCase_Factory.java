package com.example.holdings.domain.usecase;

import com.example.holdings.domain.repo.HoldingsRepository;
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
public final class ObservePortfolioUseCase_Factory implements Factory<ObservePortfolioUseCase> {
  private final Provider<HoldingsRepository> repoProvider;

  private final Provider<CalculatePortfolioUseCase> calculatePortfolioUseCaseProvider;

  public ObservePortfolioUseCase_Factory(Provider<HoldingsRepository> repoProvider,
      Provider<CalculatePortfolioUseCase> calculatePortfolioUseCaseProvider) {
    this.repoProvider = repoProvider;
    this.calculatePortfolioUseCaseProvider = calculatePortfolioUseCaseProvider;
  }

  @Override
  public ObservePortfolioUseCase get() {
    return newInstance(repoProvider.get(), calculatePortfolioUseCaseProvider.get());
  }

  public static ObservePortfolioUseCase_Factory create(Provider<HoldingsRepository> repoProvider,
      Provider<CalculatePortfolioUseCase> calculatePortfolioUseCaseProvider) {
    return new ObservePortfolioUseCase_Factory(repoProvider, calculatePortfolioUseCaseProvider);
  }

  public static ObservePortfolioUseCase newInstance(HoldingsRepository repo,
      CalculatePortfolioUseCase calculatePortfolioUseCase) {
    return new ObservePortfolioUseCase(repo, calculatePortfolioUseCase);
  }
}
