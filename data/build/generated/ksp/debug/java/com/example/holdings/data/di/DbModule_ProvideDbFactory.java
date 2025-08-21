package com.example.holdings.data.di;

import android.content.Context;
import com.example.holdings.data.local.AppDb;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class DbModule_ProvideDbFactory implements Factory<AppDb> {
  private final Provider<Context> ctxProvider;

  public DbModule_ProvideDbFactory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public AppDb get() {
    return provideDb(ctxProvider.get());
  }

  public static DbModule_ProvideDbFactory create(Provider<Context> ctxProvider) {
    return new DbModule_ProvideDbFactory(ctxProvider);
  }

  public static AppDb provideDb(Context ctx) {
    return Preconditions.checkNotNullFromProvides(DbModule.INSTANCE.provideDb(ctx));
  }
}
