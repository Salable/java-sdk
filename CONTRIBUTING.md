# Contributing

The supported Java versions are 17 and 21.

## Generated client

Do not edit files under `src/main/java/com/salable/sdk/client/`. Kiota overwrites that tree. Changes that should survive regeneration belong in `src/main/java/com/salable/sdk/` outside `client/`, or in `openapi.yaml`.

`openapi.yaml` is the pinned description. Release builds generate from this file and fail if `src/main/java/com/salable/sdk/client/` does not match it.

To refresh the description from the published Salable spec:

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

Publish the preview from the `beta` branch. semantic-release tags that branch as `v1.0.0-beta.1`, `v1.0.0-beta.2`, and so on, marks the GitHub Release as a prerelease, and deploys the jar to GitHub Packages. Maven will not select those versions for a dependency on `1.0.0`.

Merge `beta` into `main` only after the OpenAPI names have settled. A push to `main` tags the stable `v1.0.0` line, which is the compatibility promise. Until that merge, do not push these commits to `main`.

## GitHub Packages

semantic-release creates the GitHub tag and changelog, then runs `./mvnw deploy`. That publish needs the GitHub App installed on this repository with permission to write contents and packages. The repository needs the `APP_ID` variable and `PRIVATE_KEY` secret used by the other Salable SDKs.

The first successful deploy creates `com.salable:salable-sdk` on GitHub Packages. Later beta tags publish the next `1.0.0-beta.N` version to the same package.
