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
- **SDK Tools:** Android SDK Build-Tools 35.0.0, Android Emulator and Android SDK Platform-Tools.
  On Windows, also **Android Emulator hypervisor driver** (or turn on Windows Hypervisor Platform in
  Windows Features), and **Google USB Driver** if you'll use a Pixel device.

### 3. Gradle 8.13 (optional)

The project builds with Gradle 8.13 through the Gradle wrapper, which downloads it on the first sync
if it isn't already on your machine. This step is optional: it saves a minute or two in the
interview by downloading Gradle 8.13 ahead of time. If you'd rather not install Gradle, skip it.

To do it, install any version of Gradle, then use it to fetch 8.13 into Gradle's cache.

**macOS or Linux.** Install Gradle with `brew install gradle` (macOS) or `sdk install gradle`
([SDKMAN!](https://sdkman.io)), then run in a terminal:

```bash
mkdir -p ~/gradle-warmup && cd ~/gradle-warmup && touch settings.gradle.kts && gradle wrapper --gradle-version 8.13 --distribution-type bin && ./gradlew --version
```

**Windows.** Install Gradle with `scoop install gradle` ([Scoop](https://scoop.sh)) or
`choco install gradle` ([Chocolatey](https://chocolatey.org)), then run in PowerShell:

```powershell
New-Item -ItemType Directory -Force "$HOME\gradle-warmup" | Out-Null; Set-Location "$HOME\gradle-warmup"; New-Item -ItemType File -Force settings.gradle.kts | Out-Null; gradle wrapper --gradle-version 8.13 --distribution-type bin; .\gradlew.bat --version
```

The last command should print `Gradle 8.13`. Gradle 8.13 is now in the `.gradle/wrapper/dists` folder
in your home folder (`%USERPROFILE%\.gradle\wrapper\dists` on Windows), where the project's wrapper
looks for it, so it won't be downloaded again during the interview. You can delete the
`gradle-warmup` folder afterwards.

The project's libraries still download the first time you sync it (a few minutes on a normal
connection), so join from a fast, stable network.

### 4. An emulator or a device

You'll run the app during the interview, so have one of these ready:

- **Emulator (recommended):** in **Device Manager**, create a virtual device, for example a Pixel with
  an API 35 system image: x86_64 on Windows, Linux and Intel Macs, arm64-v8a on Apple silicon Macs.
  Start it once before the interview so its first boot is out of the way, and have it running when
  the interview starts.
- **Physical device:** Android 7.0 (API 24) or newer, with developer options and USB debugging turned
  on. Check that Android Studio lists it before the interview. On Windows this can need your phone
  maker's USB driver.

### 5. AI tools, if you're using them

Installed and signed in, with any IDE plugins set up.

### Checklist

- [ ] Android Studio Narwhal or newer, with JDK 17 or 21
- [ ] Android SDK Platform 35 and Build-Tools 35.0.0 installed
- [ ] Optional: the Gradle 8.13 warm-up command prints `Gradle 8.13`
- [ ] An emulator that boots, or a device Android Studio can see
- [ ] Git installed (Git for Windows on Windows), and able to clone from GitHub
- [ ] AI tools signed in, if you're using them

## At the start of the interview

1. Clone the repository from the link you're given, and open its root folder in Android Studio.
2. Let Gradle sync. The first sync downloads the project's libraries.
3. Run the `app` configuration on your emulator or device.
4. Run the unit tests with `./gradlew testDebugUnitTest` (on Windows, `.\gradlew.bat testDebugUnitTest`).
   Some tests fail; that's expected.

If Gradle can't find your Android SDK, create a `local.properties` file (it's gitignored) with:

```properties
sdk.dir=/absolute/path/to/Android/sdk
```

On Windows, escape the colon and backslashes, for example
`sdk.dir=C\:\\Users\\you\\AppData\\Local\\Android\\Sdk`.

## Repository docs

- `CANDIDATE_PROMPT.md`: what to expect in the interview
- `AGENTS.md`: architecture rules, for people and AI agents
- `UI_SPEC.md`: design tokens and components
