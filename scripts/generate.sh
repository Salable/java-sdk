#!/usr/bin/env bash
# Regenerate the Kiota client from the pinned OpenAPI document.
set -euo pipefail

root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$root"

kiota="${KIOTA:-kiota}"

"$kiota" generate \
  --openapi ./openapi.yaml \
  --output ./src/main/java/com/salable/sdk/client \
  --language java \
  --class-name Salable \
  --namespace-name com.salable.sdk.client \
  --clean-output \
  --exclude-backward-compatible \
  --log-level error

# import is a Java keyword. Kiota names the navigator importEscaped and the
# HTTP path stays /api/products/import. Leave that name in place.
