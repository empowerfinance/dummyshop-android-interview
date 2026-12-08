# Android interview: what to expect

This is a 60-minute, hands-on interview in this repository. You'll work in a small shop app with one
interviewer: you'll investigate and fix a few problems, then work on a small feature from a design.
Please think out loud. We care more about how you reach an answer than about finishing everything.

## AI tools

You choose whether to use AI tools, and any tool is fine. Let your recruiter know your choice before
the interview so we can plan the time. If you use AI, we'll ask you to explain the code you keep.

## Before the interview

Please have this working before you join. Setup problems eat into your time.

- [ ] Android Studio (recent stable) with JDK 17 and the Android SDK
- [ ] An emulator or device
- [ ] This repository cloned, opened in Android Studio and synced. There's no need to fork it
- [ ] The app builds and launches. It's fine if it doesn't work correctly yet
- [ ] `./gradlew testDebugUnitTest` runs. Some tests fail; that's expected
- [ ] Your AI tools set up and signed in, if you're using them

If Gradle can't find your Android SDK, create `local.properties` (it's gitignored) containing
`sdk.dir=/absolute/path/to/Android/sdk`.

You don't need to study the code in advance. Reading `README.md` and `AGENTS.md` is enough.

## What we look at

- How you investigate a problem and decide what's causing it
- How you weigh trade-offs and explain your choices
- How you work within an existing architecture: modules, base classes, analytics and design system
- How you turn a design with an incomplete spec into working software, including asking questions
- How you check your work

## The codebase

- Jetpack Compose, MVVM, Hilt, Kotlin coroutines and Flow
- Retrofit, OkHttp and Moshi, against the public [DummyJSON](https://dummyjson.com/docs/products) API
- Gradle modules: `README.md` lists them and `AGENTS.md` explains the rules

If you have questions before the interview, contact your recruiter.
