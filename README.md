# Papa's Ledger (પપાનું ખાતું)

Private sideloaded Android ledger for a vulcanized-rubber shop in Gujarat. Dad speaks Gujarati; the app turns voice and receipt photos into confirmed ledger entries. This repo is the foundation only: domain model, Gujarati amount parse/read-back, one large-text recent-entries screen, and CI that builds a debug APK.

## Stack

- Kotlin, Jetpack Compose (`:app`)
- Pure Kotlin domain module (`:domain`) — ledger model, amount parsing, read-back text
- minSdk 26, target/compile SDK 35
- Unit tests on the JVM (JUnit 5)
- GitHub Actions: `./gradlew test` + `./gradlew assembleDebug`, APK uploaded as an artifact

## Build

```bash
./gradlew test
./gradlew assembleDebug
```

Debug APK: `app/build/outputs/apk/debug/app-debug.apk`

Release signing is not configured yet. A release keystore will live in GitHub Actions secrets later — never commit a keystore or signing passwords to this repo.

## Conventions

- **One change per PR.** Keep diffs small and reviewable.
- **Money is integer paise (`Long`).** Never floating-point rupees.
- **Append-only ledger.** Corrections are new entries that reference the row they correct. Nothing edits or deletes history.
- **No secrets in the repo or APK.** Future AI keys belong in a Supabase Edge Function, not the client.
- **Dad's flow has no forms and no keyboard.** Family review is a large-Gujarati list only.

Voice conversation, receipt scanning, and Supabase sync land in later PRs.
