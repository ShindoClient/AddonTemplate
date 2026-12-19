# ShindoClient Addon Template

## Requirements

- JDK 17 or newer to run Gradle

No Minecraft, ForgeGradle or client sources are needed.

## Make it yours

1. Rename the package `com.example.addon` and `rootProject.name`.
2. Edit `src/main/resources/shindo.addon.json` (`id` must be unique: `a-z 0-9 _ -`).

## Manifest

| Field | Required | Shown in the Addons page |
|---|---|---|
| `id` | yes | - |
| `name` | yes | Title |
| `version` | yes | Version |
| `description` | no | Description |
| `authors` | no | "by ..." |
| `icon` | no | Path of a PNG inside the jar, at most 1024x1024 and 1 MB. A default icon is used without it |
| `github` | no | GitHub button. Only `https://github.com/...` links are accepted |
| `main` | yes | - |
| `api` | yes | - |


## Build and install

    ./gradlew build
    ./gradlew installAddon -PgameDir=/path/to/.minecraft

Restart the client. The modules appear in the mod menu.

## Rules

- Declare modules' settings and listeners in the constructor; register modules and commands in `onLoad`.
- Keep `compileOnly` for the API and the Kotlin stdlib.
- Third-party libraries are not bundled by default. If you add one, shade and relocate it into your jar.
- `ChatReceiveEvent` runs on the network thread.
- Addons cannot use mixins or Minecraft classes in API version 1.
