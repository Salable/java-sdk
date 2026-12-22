# Contributing

The supported Java versions are 17 and 21.

## API versions

`versions.json` lists the API versions this package ships. The PR and release workflows build exactly what it lists:

```json
{
  "about": "...",
  "fields": { "version": "...", "spec": "...", "status": "...", "sunset": "..." },
  "versions": [
    { "version": "v1", "spec": "https://salable.app/openapi.yaml", "status": "deprecated", "sunset": "2027-06-30" },
    { "version": "v2", "spec": "https://salable.app/openapi.v2.yaml", "status": "active" }
  ]
}
```

`about` and `fields` are documentation: they describe each property and when to change it, and the scripts ignore them. Only `versions` is read.

| Field | Meaning |
|-------|---------|
| `version` | `v` and a number. It is the value sent on the `version` header. `v1` is the plain client, `new Salable(...)`. Any other version is a factory on it: `v2` gives `Salable.v2(...)` and `Salable.v2Builder(...)`. |
| `spec` | URL of that version's OpenAPI description, or a path relative to the repository root. |
| `status` | `active` or `deprecated`. At least one entry must be active. |
| `sunset` | Optional `YYYY-MM-DD`. Quoted in the deprecation warning. |

To change what is published, edit this file and let the workflows run. No other file needs to change to add or deprecate a version.

`new Salable(...)` is `v1` permanently. Do not repoint it at a newer version: a package upgrade would then change which API version existing code calls, with no compile error where the shapes happen to match.

| Change | Edit | Commit type |
|--------|------|-------------|
| Add a version | Add an entry | `feat:` |
| Deprecate a version | Set `status` to `deprecated`, and `sunset` if there is a date | `feat:` |
| Remove a version | Delete the entry | `feat!:` |

Removing a version also means moving the hand-written tests and the README examples off it. The tests name their version at the top of `SalableTest.java`. Once `v1` is removed there is no `new Salable(...)`; `Salable` remains as the home of the `Salable.v2(...)` entry points.

## Generated client

Nothing generated is committed, and git ignores it. Do not edit those files. `scripts/generate.sh` rebuilds all of it from `versions.json`:

- `src/main/java/com/salable/sdk/client/`: the Kiota client for `v1`, in the package `com.salable.sdk.client`. Later versions are in `client/v2/`, `client/v3/`, in `com.salable.sdk.client.v2`, `com.salable.sdk.client.v3`.
- `src/main/java/com/salable/sdk/Salable.java`: the `v1` client, the `Salable.v2(...)` entry points, and `Salable.API_VERSIONS`.
- `src/main/java/com/salable/sdk/SalableV2.java` and so on: the client class for each later version.

Everything the versions share (authentication, retries, the User-Agent, the version header) is hand-written in `SalableBase.java` and does not name a version. Changes that should survive regeneration belong there. Changes to the API surface belong in the published spec; the SDK generates from it unmodified.

The specs are not committed either. `generate.sh` downloads each one into `specs/` on every run. It needs [Kiota](https://github.com/microsoft/kiota) 1.40, `jq`, and `curl`:

```bash
./scripts/generate.sh
```

The jar published to Maven Central is built after generating, so it contains the generated classes.

`import` is a Java keyword, so Kiota names the `/api/products/import` navigator `importEscaped`. The HTTP path stays `/api/products/import`.

## Checks

Generate first, then:

```bash
./mvnw -B spotless:check test
```

Spotless checks the hand-written sources only. One test checks every built version without naming any: each has an entry point, the right request builders, and sends its own `version` header.

## Commits and versions

Use conventional commits. `feat` and `fix` drive minor and patch releases. A breaking spec change uses `feat!:` or a `BREAKING CHANGE:` footer.

A push to `main` or `beta` runs the Release SDK workflow. The Salable API pipeline dispatches it when the published spec changes, and you can also run it by hand from the Actions tab. Every run downloads the spec for each version in `versions.json` once, runs the pull request checks on every supported Java version against those specs, then generates, tests, and releases from the same files. A dispatched run adds an empty `fix: openapi spec updated` commit so a patch version is cut.

Publish the preview from the `beta` branch. semantic-release tags that branch as `v1.0.0-beta.1`, `v1.0.0-beta.2`, and so on, marks the GitHub Release as a prerelease, and publishes the signed jar to Maven Central. Maven will not select those versions for a dependency on `1.0.0`.

`v1.0.0` is published from `main`. A push to `main` tags the next stable version. The `beta` branch remains the prerelease line.

## Publishing

semantic-release creates the GitHub tag and changelog, then runs `./mvnw deploy -P central`. That profile signs the artifacts, attaches Javadoc, and uploads the bundle with `central-publishing-maven-plugin`. Central publishes it after validation.

Before the first release:

1. Verify the `app.salable` namespace at [central.sonatype.com](https://central.sonatype.com).
2. Generate a user token and store it as the `CENTRAL_USERNAME` and `CENTRAL_PASSWORD` secrets.
3. Store an ASCII-armored GPG private key as `GPG_PRIVATE_KEY` and its passphrase as `MAVEN_GPG_PASSPHRASE`.
4. Install the `java-sdk-release` GitHub App on `Salable/java-sdk` with **Contents**, **Issues**, and **Pull requests** set to read and write. Set the `CLIENT_ID` variable to the app's Client ID and `PRIVATE_KEY` to its private key. The app tags the release. It does not publish to Central.
