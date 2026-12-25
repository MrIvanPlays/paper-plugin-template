# Paper plugin template

A Gradle (Kotlin DSL) starting point for Paper plugins on Java 25.

## Using it

1. Create a repository with **Use this template** on GitHub and clone it.
2. Change the name in `settings.gradle.kts`.
3. Rename the package and the class in `src/main/java`, and set `main` in `build.gradle.kts` to match.
4. Check `group`, the author and the website in `build.gradle.kts`, and the names in `LICENSE` and
   `license-header.txt`.
5. Remove the dependencies you don't need, and replace this README.

GitHub Actions doesn't publish releases until the name in `settings.gradle.kts` is changed.

## What's inside

- **Paper API**, with a generated `plugin.yml` (`bukkitPluginYaml` in `build.gradle.kts`)
- **Lombok**, **StrokkCommands** and **AnnotationConfig**
- **Shadow**, for shading dependencies
- **Spotless** with [open-java-format](https://openjavaformat.dev/) and a license header, and **SpotBugs**. Both run
  with every build.
- **GitHub Actions**: builds every push and pull request, and releases every push to the default branch. Put
  `[ci skip]` in the commit message to skip that.

All versions are in `gradle/libs.versions.toml`.

## Commands

| Command | Description |
|---|---|
| `./gradlew build` | Builds the plugin into `build/libs` and runs all checks |
| `./gradlew spotlessApply` | Formats the code |
| `./gradlew runServer` | Starts a test server with the plugin (this accepts the [Minecraft EULA](https://aka.ms/MinecraftEULA)) |

The version is `1.0-b<build number>` on GitHub Actions and `1.0-bunknown` locally.
