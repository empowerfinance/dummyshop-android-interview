# DummyShop: rules for contributors and agents

DummyShop is a Jetpack Compose app split into Gradle modules. Follow these rules for any change.

## Modules and dependencies

| Kind | Modules | May depend on |
| --- | --- | --- |
| App shell | `:app` | Anything |
| Feature | `:feature:products`, `:feature:cart` | Foundation modules, and another feature's `-data` module |
| Feature data | `:feature:<name>-data` (none yet) | Foundation modules only |
| Foundation | `:core:analytics`, `:core:arch`, `:core:networking`, `:design-system` | Libraries only, not other modules |

- A feature never depends on another feature, and nothing depends on `:app`.
- If a feature truly needs another feature's data, split that data (its API, models and store) into a
  `:feature:<name>-data` module. The owning feature and the feature that needs it both depend on the
  `-data` module, never on each other. Don't split a feature until another feature needs its data.
- Put new code in the module that owns it. `:app` only wires features together (navigation, Hilt).
- Each feature has one public entry point, `<Feature>Navigation`. Everything else in a feature is `internal`.
  A `-data` module's public API is only what other features use; everything else in it is `internal`.
- Each feature binds its own dependencies in a Hilt module inside the feature.

## ViewModels

- Screen ViewModels extend `StatefulViewModel<Action, Event, Data>` from `:core:arch` and expose `ViewState`.
- The UI sends `Action`s through `onAction`. One-off effects, such as showing a snackbar or navigating,
  go out as `Event`s through `sendEvent`, not in the state.
- Keep data on screen while work runs: use `ViewState.Loaded.Refreshing` for reloads and
  `ViewState.Loaded.Processing` for user actions, rather than going back to `InitialLoading`.

## UI

- Build screens from the `:design-system` components (`ShopScaffold`, `ShopText`, `ShopCard` and so on).
  Feature modules don't depend on Material3.
- If a screen needs something the design system lacks, add it to `:design-system`.
- Use the tokens in `ShopTheme.colors`, `ShopTheme.spacing`, `ShopTheme.radius` and `ShopTextStyle`.
  Don't hard-code a colour or dp value that has a token. `UI_SPEC.md` lists them.

## Analytics

- Log through `EventLogger.log(LogEvent)`. Build events with the `LogEvent` builders:
  `screen`, `buttonTap`, `userSelection`, `impression`.
- Log from the ViewModel, in response to an action, never from a Composable.
- Log the `screen` event when the screen appears, not on every recomposition or reload.
- Each event goes to the destinations listed on it. By default that is technical health, product
  analytics and session replay. Exposure events (`LogEvent.experiment`) go to technical health and product
  analytics.
- In a debug build every delivered event is printed to Logcat under the tag `DummyShopEvents`, one line per
  destination.
- In tests, use `FakeEventLogger` and assert on `loggedEvents`.

## Feature gates and experiments

- Keys live in `ExperimentConfig`: `KEY_FG_*` for gates, `KEY_EXP_*` for experiments.
- Read gates with `RemoteValueProvider.getBoolean` and experiments with `getExperimentVariant`. Both
  suspend until remote values have loaded.
- Every read logs an exposure (once per key per session), so read a key where the user is about to see
  the difference, not earlier. Don't log exposures yourself.
- Treat `ExperimentConfig.Variant.EXCLUDED` (not in the experiment) as control.
- To try a key locally, give it a value in `RemoteValues` in `:app`'s `AppAnalyticsModule`.
- In tests, use `FakeRemoteValueProvider` and check `exposedKeys`.

## Code

- Log with Timber, not `android.util.Log`.
- Network and repository calls return `Outcome` instead of throwing.

## Tests

- Unit tests use JUnit 4 and `kotlinx-coroutines-test`.
- Prefer hand-written fakes over mocking libraries.
- Run `./gradlew testDebugUnitTest` before calling a change done.
