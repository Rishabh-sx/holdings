# HoldingsMVI (XML, Clean Architecture + MVI)

**Modules**
- `:app` – DI entry, activity shell
- `:domain` – Models, Repository interface, Use cases
- `:data` – Retrofit, Room, Repository implementation, DI modules
- `:feature-holdings` – MVI (State/Intent/Effect, ViewModel) + XML UI (Fragment, Adapter)

**Smart Gradle**
- Kotlin DSL + Version Catalog (`gradle/libs.versions.toml`)
- Convention Plugins in `build-logic/` (`com.acme.android.application`, `com.acme.android.library`, `com.acme.jvm.library`)
- Configuration Cache + Parallel + Build Cache enabled in `gradle.properties`
- Centralized dependency bundles

**Run**
1. Open in Android Studio (Hedgehog+).
2. Sync. (If Studio asks for wrapper, generate it from *File → Settings → Gradle* or run `gradle wrapper` with local Gradle.)
3. Run the app.

**Endpoint**
`https://35dee773a9ec441e9f38d5fc249406ce.api.mockbin.io/` – DTO assumes fields: `symbol, quantity, ltp, avgPrice, close`.
Update `HoldingDto` if your JSON keys differ.
