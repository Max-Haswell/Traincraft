# Policy: Releasing new versions

This is a standing rule for this repository and must always be followed.

## Rule

- **Always automatically produce a release of a new version** that contains the
  latest changes — do not wait for an explicit request each time changes are
  made.
- **Bump the version by +1 for every subsequent change set.** A "version" has two
  forms that must stay in sync:
  - **External / display version**: the tag, the release title and the mod file
    name use `v<N>` (e.g. `v2`).
  - **Internal version**: the value in `build.properties`, `mcmod.info` and
    `Info.java` is `<N>.0.0` (e.g. `2.0.0`).
  - So the next release after `v1` is: tag/title/file = `v2`, internal version
    `2.0.0`; the one after that is `v3` / `3.0.0`, and so on.
- After making code changes, versioning or CI changes that constitute a new
  release, automatically:
  1. Bump the internal version to `<N>.0.0` consistently across
     `build.properties`, `mcmod.info` and `Info.java` (and any other
     version-bearing files), where `<N>` is the next integer.
  2. Tag the release commit with `v<N>` on the current branch.
  3. Create the GitHub Release through CI (the workflow builds the jar and
     publishes it to the release assets automatically on the `release` event).
  4. Use the established release-note style:
     - `## Внесённые изменения` — table `# | Описание изменений | Коммит`
     - `## Установка` — step-by-step installation instructions
     - `## Содержание` — short description of the mod
  5. Ensure the release title follows `Traincraft - v<N>` and the mod file is
     named `Traincraft-v<N>.jar` (the CI workflow builds the jar and uploads it
     to the release assets).
- **Always state at the end which release was produced** (tag, title, version,
  and link) in the final response.
- Do not ask the user to repeat the request for a release.

## Release naming convention

- Tag: `v<N>` (e.g. `v1`, `v2`, `v3`)
- Release title: `Traincraft - v<N>`
- Mod file: `Traincraft-v<N>.jar`
- Internal version (`build.properties` / `mcmod.info` / `Info.java`): `<N>.0.0`

## CI behavior

- The `Java CI with Gradle` workflow builds the mod on the `release` event and
  automatically uploads the built jar to the release assets
  (`contents: write` permission granted to the job).
- The workflow also supports manual `workflow_dispatch` with a `tag` input to
  (re)publish a build to a given tag.
