# Policy: Releasing new versions

This is a standing rule for this repository and must always be followed.

## Rule

- **Always automatically produce a release of a new version** that contains the
  latest changes — do not wait for an explicit request each time changes are
  made.
- After making code changes, versioning or CI changes that constitute a new
  release, automatically:
  1. Bump the version consistently across `build.properties`, `mcmod.info` and
     `Info.java` (and any other version-bearing files).
  2. Tag the release commit on the current branch.
  3. Create the GitHub Release through CI (the workflow builds the jar and
     publishes it to the release assets automatically on the `release` event).
  4. Use the established release-note style:
     - `## Внесённые изменения` — table `# | Описание изменений | Коммит`
     - `## Установка` — step-by-step installation instructions
     - `## Содержание` — short description of the mod
  5. Ensure the release title follows `Traincraft - <version>` and the mod file
     is named `Traincraft-<version>.jar` (the CI workflow builds the jar and
     uploads it to the release assets).
- **Always state at the end which release was produced** (tag, title, version,
  and link) in the final response.
- Do not ask the user to repeat the request for a release.

## Release naming convention

- Tag: `v<version>` (e.g. `v1`, `v1.1`)
- Release title: `Traincraft - v<version>`
- Mod file: `Traincraft-v<version>.jar`

## CI behavior

- The `Java CI with Gradle` workflow builds the mod on the `release` event and
  automatically uploads the built jar to the release assets
  (`contents: write` permission granted to the job).
- The workflow also supports manual `workflow_dispatch` with a `tag` input to
  (re)publish a build to a given tag.
