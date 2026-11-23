# Contributing

The supported Java versions are 17 and 21.

## Generated client

Do not edit files under `src/main/java/com/salable/sdk/client/`. Kiota overwrites that tree. Changes that should survive regeneration belong in `src/main/java/com/salable/sdk/` outside `client/`, or in `openapi.yaml`.

`openapi.yaml` is the pinned description. The drift check generates from this file and fails if `src/main/java/com/salable/sdk/client/` does not match it.

A dispatched release downloads the published spec, prepares it, regenerates the client, and commits that result as `fix: openapi spec updated`. To refresh the description locally:

```bash
curl -fsSL https://salable.app/openapi.yaml -o openapi.yaml
SOURCE=openapi.yaml ruby scripts/prepare-openapi.rb
```

`scripts/prepare-openapi.rb` is safe to run again. It names anonymous object schemas, types `limit` as an integer and `includeArchived` as a boolean, adds 403 and 404 error bodies, and adds discriminators where object unions already expose a unique `const` property.

Regenerate the client with [Kiota](https://github.com/microsoft/kiota) 1.35:

```bash
./scripts/generate.sh
```

Commit `openapi.yaml` and `src/main/java/com/salable/sdk/client/` (including `kiota-lock.json`) together.

`import` is a Java keyword, so Kiota names the `/api/products/import` navigator `importEscaped`. The HTTP path stays `/api/products/import`.

## Checks

```bash
./mvnw -B spotless:check test
```

## Commits and versions

Use conventional commits. `feat` and `fix` drive minor and patch releases. A breaking spec change uses `feat!:` or a `BREAKING CHANGE:` footer.

Publish the preview from the `beta` branch. semantic-release tags that branch as `v1.0.0-beta.1`, `v1.0.0-beta.2`, and so on, marks the GitHub Release as a prerelease, and publishes the signed jar to Maven Central. Maven will not select those versions for a dependency on `1.0.0`.

Merge `beta` into `main` only after the OpenAPI names have settled. A push to `main` tags the stable `v1.0.0` line, which is the compatibility promise. Until that merge, do not push these commits to `main`.

## Maven Central

semantic-release creates the GitHub tag and changelog, then runs `./mvnw deploy -P central`. That profile signs the artifacts, attaches Javadoc, and uploads the bundle with `central-publishing-maven-plugin`. Central publishes it after validation.

Before the first release:

1. Verify the `app.salable` namespace at [central.sonatype.com](https://central.sonatype.com).
2. Generate a user token and store it as the `CENTRAL_USERNAME` and `CENTRAL_PASSWORD` secrets.
3. Store an ASCII-armored GPG private key as `GPG_PRIVATE_KEY` and its passphrase as `MAVEN_GPG_PASSPHRASE`.
4. Install the `java-sdk-release` GitHub App on `Salable/java-sdk` with **Contents**, **Issues**, and **Pull requests** set to read and write. Set the `CLIENT_ID` variable to the app's Client ID and `PRIVATE_KEY` to its private key. The app tags the release. It does not publish to Central.
