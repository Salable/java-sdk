#!/usr/bin/env bash
# Build one Kiota client per API version listed in versions.json, plus the entry
# points that select them. v1 is the plain client, new Salable(...), in the package
# com.salable.sdk.client. Every later version is a factory on it, Salable.v2(...), in
# com.salable.sdk.client.v2. That mapping is permanent: Salable never moves to a newer
# version. See CONTRIBUTING.md.
#
# Each entry's spec is a URL or a path relative to the repository root. To build a
# version from another spec without editing the map, set SALABLE_SPEC_<VERSION>,
# for example SALABLE_SPEC_V1=./openapi.yaml.
set -euo pipefail

root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$root"

kiota="${KIOTA:-kiota}"
map="versions.json"

# versions.json documents its own fields under "about" and "fields". Only the
# "versions" list is read.
list="$(mktemp)"
trap 'rm -f "$list"' EXIT
jq '.versions' "$map" > "$list"
src="src/main/java/com/salable/sdk"
out="$src/client"

jq -e '
  type == "array" and length > 0
  and all(.[];
    (.version | type == "string" and test("^v[0-9]+$"))
    and (.spec | type == "string" and length > 0)
    and (.status == "active" or .status == "deprecated")
    and ((.sunset // "2000-01-01") | type == "string" and test("^[0-9]{4}-[0-9]{2}-[0-9]{2}$")))
  and ([.[].version] | length == (unique | length))
  and any(.[]; .status == "active")
' "$list" > /dev/null || {
  echo "generate: \"versions\" in $map must be a non-empty list of {version: \"vN\", spec, status: active|deprecated, sunset?: YYYY-MM-DD} with unique versions and at least one active" >&2
  exit 1
}

rm -rf "$out" specs "$src/Salable.java" "$src"/SalableV[0-9]*.java
mkdir -p "$out" specs

newest_active="$(jq -r '[.[] | select(.status == "active") | .version] | sort_by(ltrimstr("v") | tonumber) | last' "$list")"

plain="v1"
has_plain=false
plain_deprecated=""
plain_annotation=""
factories=""
names=""

while IFS=$'\t' read -r version spec status sunset; do
  number="${version#v}"
  override="SALABLE_SPEC_V${number}"
  spec="${!override:-$spec}"

  if [[ "$spec" =~ ^https?:// ]]; then
    curl -fsSL "$spec" -o "specs/$version.yaml"
    spec="specs/$version.yaml"
  fi
  [[ -f "$spec" ]] || { echo "generate: spec for $version not found at $spec" >&2; exit 1; }

  package="com.salable.sdk.client.$version"
  target="$out/$version"
  if [[ "$version" == "$plain" ]]; then
    package="com.salable.sdk.client"
    target="$out"
  fi

  # No clean-output flag: the tree was removed above, and v1 shares its directory
  # with the later versions' subdirectories.
  "$kiota" generate \
    --openapi "$spec" \
    --output "$target" \
    --language java \
    --class-name Salable \
    --namespace-name "$package" \
    --exclude-backward-compatible \
    --log-level error

  deprecated=""
  annotation=""
  if [[ "$status" == "deprecated" ]]; then
    message="Salable API $version is deprecated"
    [[ -n "$sunset" ]] && message+=" and stops working after $sunset"
    message+=". Use Salable.v${newest_active#v}."
    deprecated="
   *
   * @deprecated $message"
    annotation="  @Deprecated"$'\n'
  fi

  names+="${names:+, }\"$version\""

  if [[ "$version" == "$plain" ]]; then
    has_plain=true
    plain_deprecated="$deprecated"
    plain_annotation="$annotation"
    continue
  fi

  class="SalableV$number"
  factories+="
  /**
   * Returns a client for Salable API $version. Its request builders and models are the $version shapes,
   * and every request sends {@code version: $version}.
   *
   * @param apiKey secret API key; blank values are rejected$deprecated
   */
${annotation}  public static $class $version(String apiKey) {
    return new $class.Builder(apiKey).build();
  }

  /**
   * Starts a client for Salable API $version that sends {@code apiKey} as a Bearer token.$deprecated
   */
${annotation}  public static $class.Builder ${version}Builder(String apiKey) {
    return new $class.Builder(apiKey);
  }
"

  cat > "$src/$class.java" <<JAVA
// Written by scripts/generate.sh from versions.json. Do not edit.
package com.salable.sdk;

/** Client for Salable API $version. Create one with {@code Salable.$version(...)}. */
public final class $class extends SalableBase {
  /** Root request builder for Salable API $version. */
  public final $package.api.ApiRequestBuilder api;

  private $class(Builder builder) {
    super(builder, "$version");
    this.api = new $package.Salable(adapter).api();
  }

  /** Configures a {@link $class} client. */
  public static final class Builder extends AbstractBuilder<$class, Builder> {
    Builder(String apiKey) {
      super(apiKey);
    }

    @Override
    Builder self() {
      return this;
    }

    @Override
    public $class build() {
      return new $class(this);
    }
  }
}
JAVA
done < <(jq -r 'sort_by(.version | ltrimstr("v") | tonumber) | .[] | [.version, .spec, .status, (.sunset // "")] | join("\t")' "$list")

versions_field="  /** API versions this package was built with, oldest first. */
  public static final java.util.List<String> API_VERSIONS = java.util.List.of($names);"

if $has_plain; then
  cat > "$src/Salable.java" <<JAVA
// Written by scripts/generate.sh from versions.json. Do not edit.
package com.salable.sdk;

/**
 * Official Java client for the Salable API. {@code new Salable("your-api-key")} is the $plain client:
 * its request builders and models are the $plain shapes, and every request sends {@code version:
 * $plain}. Later API versions are separate clients created from here, for example {@code
 * Salable.v2(...)}.
 */
public final class Salable extends SalableBase {
$versions_field

  /** Root request builder for Salable API $plain. */
  public final com.salable.sdk.client.api.ApiRequestBuilder api;

  /**
   * Returns a client for Salable API $plain that sends {@code apiKey} as a Bearer token.
   *
   * @param apiKey secret API key; blank values are rejected$plain_deprecated
   */
${plain_annotation}  public Salable(String apiKey) {
    this(new Builder(apiKey));
  }

  private Salable(Builder builder) {
    super(builder, "$plain");
    this.api = new com.salable.sdk.client.Salable(adapter).api();
  }

  /**
   * Starts a client for Salable API $plain that sends {@code apiKey} as a Bearer token.$plain_deprecated
   */
${plain_annotation}  public static Builder builder(String apiKey) {
    return new Builder(apiKey);
  }
$factories
  /** Configures a {@link Salable} client. */
  public static final class Builder extends AbstractBuilder<Salable, Builder> {
    Builder(String apiKey) {
      super(apiKey);
    }

    @Override
    Builder self() {
      return this;
    }

    @Override
    public Salable build() {
      return new Salable(this);
    }
  }
}
JAVA
else
  cat > "$src/Salable.java" <<JAVA
// Written by scripts/generate.sh from versions.json. Do not edit.
package com.salable.sdk;

/**
 * Entry points for the Salable API clients, for example {@code Salable.v2(...)}. API $plain has been
 * removed from this package, so there is no {@code new Salable(...)}.
 */
public final class Salable {
$versions_field

  /** Production Salable API origin. */
  public static final String DEFAULT_BASE_URL = SalableBase.DEFAULT_BASE_URL;

  /** Applied when the caller does not pass a custom HTTP client. */
  public static final java.time.Duration DEFAULT_TIMEOUT = SalableBase.DEFAULT_TIMEOUT;

  private Salable() {}

  /** Package version from the jar manifest, or {@code 0.0.0} for a local checkout. */
  public static String version() {
    return SalableBase.version();
  }
$factories}
JAVA
fi
