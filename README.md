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

## Before your interview

You'll get the link to this repository at the start of the interview. Please get your machine ready
a few days before, so that on the day you only need to clone the project and sync Gradle. Setup
problems come out of your interview time.

### 1. Android Studio and JDK

- Android Studio Narwhal (2025.1.1) or newer.
- JDK 17 or 21. The JDK bundled with Android Studio works.

### 2. Android SDK

In Android Studio, open **Settings → Languages & Frameworks → Android SDK** and install:

- **SDK Platforms:** Android 15 (API 35)
- **SDK Tools:** Android SDK Build-Tools 35.0.0, Android Emulator and Android SDK Platform-Tools

If you have the Android command-line tools, this does the same:

```bash
"$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager" "platforms;android-35" "build-tools;35.0.0" "platform-tools" "emulator"
```

### 3. Gradle 8.13

The project builds with Gradle 8.13 through the Gradle wrapper. To download it ahead of time, install
any version of Gradle (for example `brew install gradle` on macOS, or `sdk install gradle` with
[SDKMAN!](https://sdkman.io)), then run:

```bash
mkdir -p ~/gradle-warmup && cd ~/gradle-warmup && touch settings.gradle.kts && gradle wrapper --gradle-version 8.13 --distribution-type bin && ./gradlew --version
```

The last line should print `Gradle 8.13`. Gradle 8.13 is now in `~/.gradle/wrapper/dists/`, where the
project's wrapper looks for it, so it won't be downloaded again during the interview. You can delete
`~/gradle-warmup` afterwards.

The project's libraries still download the first time you sync it (a few minutes on a normal
connection), so join from a fast, stable network.

### 4. An emulator or a device

You'll run the app during the interview, so have one of these ready:

- **Emulator (recommended):** in **Device Manager**, create a virtual device, for example a Pixel with
  an API 35 system image. Start it once before the interview so its first boot is out of the way,
  and have it running when the interview starts.
- **Physical device:** Android 7.0 (API 24) or newer, with developer options and USB debugging turned
  on. Check that Android Studio lists it before the interview.

### 5. AI tools, if you're using them

Installed and signed in, with any IDE plugins set up.

### Checklist

- [ ] Android Studio Narwhal or newer, with JDK 17 or 21
- [ ] Android SDK Platform 35 and Build-Tools 35.0.0 installed
- [ ] `./gradlew --version` in `~/gradle-warmup` prints `Gradle 8.13`
- [ ] An emulator that boots, or a device Android Studio can see
- [ ] Git installed, and able to clone from GitHub
- [ ] AI tools signed in, if you're using them

## At the start of the interview

1. Clone the repository from the link you're given, and open its root folder in Android Studio.
2. Let Gradle sync. The first sync downloads the project's libraries.
3. Run the `app` configuration on your emulator or device.
4. Run the unit tests with `./gradlew testDebugUnitTest`. Some tests fail; that's expected.

If Gradle can't find your Android SDK, create a `local.properties` file (it's gitignored) with:

```properties
sdk.dir=/absolute/path/to/Android/sdk
```

## Repository docs

- `CANDIDATE_PROMPT.md`: what to expect in the interview
- `AGENTS.md`: architecture rules, for people and AI agents
- `UI_SPEC.md`: design tokens and components
