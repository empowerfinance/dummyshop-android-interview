# Interview DummyShop (Android)

This repository is a small, purpose-built Android codebase used for technical interviews.

## What it is

- **Tech**: Jetpack Compose + MVVM + Hilt + Coroutines/Flow, split into Gradle modules
- **Data source**: [DummyJSON Products API](https://dummyjson.com/docs/products)

## Modules

| Module | What it holds |
| --- | --- |
| `:app` | Application, activity and navigation host. Wires the features together. |
| `:feature:products` | Product list and product detail: API, repository, ViewModels, screens |
| `:feature:cart` | The cart screen and its in-memory store |
| `:core:analytics` | Event logging (`EventLogger`), feature gates and experiments |
| `:core:arch` | The ViewModel base class and `ViewState` |
| `:core:networking` | OkHttp, Retrofit and Moshi setup, `Outcome`, legacy call interop |
| `:design-system` | `ShopTheme` and the Shop components screens are built from |

The rules for where code goes are in `AGENTS.md`.

## Running

### Prerequisites

- Android Studio (recent stable)
- JDK 17
- Android SDK installed (via Android Studio)

### Run the app

1. Open the repo root (`interview-dummyshop/`) in Android Studio.
2. Sync Gradle.
3. Run the `app` configuration on an emulator/device.

Run the unit tests with `./gradlew testDebugUnitTest`.

If Gradle can’t find your Android SDK, create a `local.properties` file (it is gitignored) with:

```properties
sdk.dir=/absolute/path/to/Android/sdk
```

## Repository docs

- `CANDIDATE_PROMPT.md`: what to expect in the interview
- `AGENTS.md`: architecture rules, for people and AI agents
- `UI_SPEC.md`: design tokens and components
